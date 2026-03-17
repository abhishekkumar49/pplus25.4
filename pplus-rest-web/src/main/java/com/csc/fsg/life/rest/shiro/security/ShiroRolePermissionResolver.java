package com.csc.fsg.life.rest.shiro.security;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authz.Permission;
import org.apache.shiro.authz.permission.RolePermissionResolver;
import org.apache.shiro.authz.permission.WildcardPermission;
import org.apache.shiro.session.Session;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.springframework.util.StreamUtils;

import com.csc.fsg.life.rest.exception.InternalServerErrorException;

public class ShiroRolePermissionResolver
	implements RolePermissionResolver
{
	static private final Log log = LogFactory.getLog("com.csc.fsg");
	static final String TENANT_NAME = "base";

	/**
	 * @see org.apache.shiro.authz.permission.RolePermissionResolver#resolvePermissionsInRole(java.lang.String)
	 */
	@Override
	public Collection<Permission> resolvePermissionsInRole(String roleString)
	{
		List<Permission> items = new ArrayList<>();
		JSONParser parser = new JSONParser();
		Object obj;
		JSONObject jsonObject = null;

		try {
			InputStream stream = getClass().getClassLoader().getResourceAsStream("config/userRolePermissions.json");
			String theString = StreamUtils.copyToString(stream, Charset.defaultCharset());
			obj = parser.parse(theString);
			jsonObject = (JSONObject) ((JSONObject) obj).get(TENANT_NAME);

			@SuppressWarnings("unchecked")
			List<String> permissionString = (List<String>) ((JSONObject) jsonObject.get(roleString)).get("permissions");
			for (String permission : permissionString) {
				items.add((Permission) new WildcardPermission(permission));
			}
		}
		catch (IOException | ParseException e) {
			throw new InternalServerErrorException(e);
		}

		Session shiroSession = SecurityUtils.getSubject().getSession();
		Object shiroPrincipal = SecurityUtils.getSubject().getPrincipal();
		shiroSession.setAttribute("permissions-" + shiroPrincipal, items);
		shiroSession.setAttribute("roles-" + shiroPrincipal, roleString);

		return items;
	}
}
