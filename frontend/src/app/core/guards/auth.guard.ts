import { CanActivateFn } from '@angular/router';

// TODO: integrate Keycloak / OpenID Connect here
/**
 * Currently allows every route. Once Keycloak/OIDC is wired up, this should
 * check the authenticated session and redirect to /login when absent.
 */
export const authGuard: CanActivateFn = () => {
  return true;
};
