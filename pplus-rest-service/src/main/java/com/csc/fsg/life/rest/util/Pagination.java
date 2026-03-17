package com.csc.fsg.life.rest.util;

/* Modifications: ENH1332 */

public class Pagination 
{
	private int _start;
	private int _num;
	private int _count;
	private int _total;
			
	public Pagination(int start, int num, int total)
	{
		_start = start;	_num = num;	_total = total;
		_count = (total - start + 1 < num) ? total - start + 1 : num; 
	}

	public Pagination(int start, int num, int count, int total)
	{
		_start = start;	_num = num;	_total = total; _count = count; 
	}

	public Integer getSelf() {
		return Integer.valueOf(_start);
	}

	public Integer getFirst() {
		return Integer.valueOf(1);
	}

	public Integer getNext() {
		return (_start + _count <= _total) ? Integer.valueOf(_start + _num) : null;
	}

	public Integer getPrev() {
		return (_start > 1) ? Integer.valueOf(Math.max(_start - _num,  1)) : null;
	}

	public Integer getLast() {
		return Integer.valueOf((_total / _num) * _num + 1);
	}
	
}
