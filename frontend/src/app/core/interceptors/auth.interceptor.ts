import { HttpInterceptorFn } from '@angular/common/http';

function generateCorrelationId(): string {
  return crypto.randomUUID();
}

// TODO: integrate Keycloak / OpenID Connect here
function getStubAuthToken(): string {
  return 'stub-token';
}

/**
 * Attaches an auth token and a correlation-id header to every outgoing
 * request. The token is a stub until Keycloak/OIDC is wired up.
 */
export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const authorizedReq = req.clone({
    setHeaders: {
      Authorization: `Bearer ${getStubAuthToken()}`,
      'X-Correlation-Id': generateCorrelationId(),
    },
  });

  return next(authorizedReq);
};
