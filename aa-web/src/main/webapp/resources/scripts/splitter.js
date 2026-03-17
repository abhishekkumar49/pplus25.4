/* Modifications: T0180, T0192 */

;(function($){
 
 $.fn.splitter = function(args){
	args = args || {};
	return this.each(function() {
		var zombie;
		function splitterMouseDown(evt) {			
			// create a mask to capture all events
			var mask = $("<div/>")
				.css('z-index', '10000')
				.css('backgroundColor', '#CCC')
				.css('opacity','0')
				.css('width', '100%')
				.css('height', '100%')
				.css('position', 'absolute')
				.css('top', '0')
				.css('left', '0')
				.attr('id', 'mask');
			$('body').append(mask);
			
			if (opts.outline)
				zombie = zombie || bar.clone(false).insertAfter(A);
			
			panes.css("-webkit-user-select", "none");
			bar.addClass(opts.activeClass);
			A._posSplit = A[0][opts.pxSplit] - evt[opts.eventPos];

			$('#mask')
				.bind("mousemove", splitterMouseMove)
				.bind("mouseup", splitterMouseUp);
		}
		function splitterMouseMove(evt) {
			var newPos = A._posSplit+evt[opts.eventPos];
			if (opts.outline) {
				newPos = Math.max(0, Math.min(newPos, splitter._DA - bar._DA));
				bar.css(opts.origin, newPos);
			} else 
				resplit(newPos);
		}
		function splitterMouseUp(evt) {
			$('#mask').remove();
			
			bar.removeClass(opts.activeClass);
			var newPos = A._posSplit+evt[opts.eventPos];
			if (opts.outline) {
				zombie.remove(); zombie = null;
				resplit(newPos);
			}
			panes.css("-webkit-user-select", "text");
		}
		function resplit(newPos) {
			// Constrain new splitbar position to fit pane size limits
			newPos = Math.max(A._min, splitter._DA - B._max, 
					Math.min(newPos, A._max, splitter._DA - bar._DA - B._min));
			// Resize/position the two panes
			bar._DA = bar[0][opts.pxSplit];
			bar.css(opts.origin, newPos).css(opts.fixed, splitter._DF);
			A.css(opts.origin, 0).css(opts.split, newPos).css(opts.fixed, splitter._DF);		
			
			if (opts.locked) {
				bar.css("display", "none");
				B.css(opts.origin, newPos)
				  .css(opts.split, splitter._DA-newPos).css(opts.fixed,  splitter._DF);
			} else {
				bar.css("display", "block");
				B.css(opts.origin, newPos+bar.outerWidth())
				  .css(opts.split, splitter._DA-bar.outerWidth()-newPos).css(opts.fixed,  splitter._DF);
			}
			
			panes.triggerHandler("resize");
			
			// trigger callback to signify that resize is finished
			if (opts.finishResize)
				opts.finishResize();
		}
		function dimSum(jq, dims) {
			// Opera returns -1 for missing min/max width, turn into 0
			var sum = 0;
			for (var i=1; i < arguments.length; i++)
				sum += Math.max(parseInt(jq.css(arguments[i])) || 0, 0);
			return sum;
		}
		
		// Determine settings based on incoming opts, element classes, and defaults
		var vh = (args.splitHorizontal? 'h' : args.splitVertical? 'v' : args.type) || 'v';
		var opts = $.extend({
			activeClass: 'active',	// class name for active splitter
			tabIndex: 0,			// tab order indicator
			locked: false
		},{
			v: {					// Vertical splitters:
				keyLeft: 39, keyRight: 37, cursor: "e-resize",
				splitbarClass: "vsplitbar", outlineClass: "voutline",
				type: 'v', eventPos: "pageX", origin: "left",
				split: "width",  pxSplit: "offsetWidth",  side1: "Left", side2: "Right",
				fixed: "height", pxFixed: "offsetHeight", side3: "Top",  side4: "Bottom"
			},
			h: {					// Horizontal splitters:
				keyTop: 40, keyBottom: 38,  cursor: "n-resize",
				splitbarClass: "hsplitbar", outlineClass: "houtline",
				type: 'h', eventPos: "pageY", origin: "top",
				split: "height", pxSplit: "offsetHeight", side1: "Top",  side2: "Bottom",
				fixed: "width",  pxFixed: "offsetWidth",  side3: "Left", side4: "Right"
			}
		}[vh], args);
		
		// Create jQuery object closures for splitter and both panes
		var splitter = $(this).css({position: "absolute"});
		var panes = $(">*", splitter[0]).css({
			position: "absolute", 			// positioned inside splitter container
			"z-index": "1",					// splitbar is positioned above
			"-moz-outline-style": "none"	// don't show dotted outline
		});
		var A = $(panes[0]);		// left  or top
		var B = $(panes[1]);		// right or bottom
		
		// Splitbar element, can be already in the doc or we create one
		var bar = $(panes[2] || '<div></div>')
			.insertAfter(A).css("z-index", "9000")
			.attr({"class": opts.splitbarClass, unselectable: "on"})
			.css({position: "absolute",	"user-select": "none", "-webkit-user-select": "none",
				"-khtml-user-select": "none", "-moz-user-select": "none"})
			.bind("mousedown", splitterMouseDown);
		
		
		// Use our cursor unless the style specifies a non-default cursor
		if ( /^(auto|default|)$/.test(bar.css("cursor")) )
			bar.css("cursor", opts.cursor);

		// Cache several dimensions for speed, rather than re-querying constantly
		bar._DA = bar[0][opts.pxSplit];
		splitter._PBF = $.support.boxModel? dimSum(splitter, "border"+opts.side3+"Width", "border"+opts.side4+"Width") : 0;
		splitter._PBA = $.support.boxModel? dimSum(splitter, "border"+opts.side1+"Width", "border"+opts.side2+"Width") : 0;
		A._pane = opts.side1;
		B._pane = opts.side2;
		$.each([A,B], function(){
			this._min = opts["min"+this._pane] || dimSum(this, "min-"+opts.split);
			this._max = opts["max"+this._pane] || dimSum(this, "max-"+opts.split) || 9999;
			this._init = opts["size"+this._pane]===true ?
				parseInt($.css(this[0],opts.split)) : opts["size"+this._pane];
		});
		
		// Determine initial position, get from cookie if specified
		var initPos = A._init;
		if ( !isNaN(B._init) )	// recalc initial B size as an offset from the top or left side
			initPos = splitter[0][opts.pxSplit] - splitter._PBA - B._init - bar._DA;
		
		if (isNaN(initPos))
			initPos = Math.round((splitter[0][opts.pxSplit] - splitter._PBA - bar._DA)/2);

		// Resize event propagation and splitter sizing
		if (opts.anchorToWindow) {
			// Account for margin or border on the splitter container and enforce min height
			splitter._hadjust = dimSum(splitter, "borderTopWidth", "borderBottomWidth", "marginBottom");
			splitter._hmin = Math.max(dimSum(splitter, "minHeight"), 20);
			$(window).resize(function(){
				var top = splitter.offset().top;
				var wh = $(window).height();
				splitter.css("height", Math.max(wh-top-splitter._hadjust, splitter._hmin)+"px");
				splitter.triggerHandler("resize");
			}).triggerHandler("resize");
		}
		else if (opts.resizeToWidth)
			$(window).resize(function() {
				splitter.triggerHandler("resize"); 
			});

		// Resize event handler; triggered immediately to set initial position
		splitter.resize(function(e, size) {
			// Custom events bubble in jQuery 1.3;
			if (e.target != this) return;
			// Determine new width/height of splitter container
			splitter._DF = splitter[0][opts.pxFixed] - splitter._PBF;
			splitter._DA = splitter[0][opts.pxSplit] - splitter._PBA;
			// Bail if splitter isn't visible or content isn't there yet
			// if (splitter._DF <= 0 || splitter._DA <= 0) return;
			// Re-divvy the adjustable dimension; maintain size of the preferred pane
			resplit(!isNaN(size)? size : (!(opts.sizeRight||opts.sizeBottom)? A[0][opts.pxSplit] :
				splitter._DA-B[0][opts.pxSplit]-bar._DA));
		}).triggerHandler("resize" , [initPos]);
		
		// add custom lock events
		splitter
			.bind("lock", function(e) { opts.locked = true; })
			.bind("unlock", function(e) { opts.locked = false; });
	});
};

})(jQuery);