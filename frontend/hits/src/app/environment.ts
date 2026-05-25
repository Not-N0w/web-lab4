const host = window.location.hostname;

export const environment = {
  production: false,
  keycloak: {
    url: `http://${host}:8080`,
    redirectUri: `http://${host}:4200/home`,
    postLogoutRedirectUri: `http://${host}:4200/auth`,
    realm: 'lab4',
    clientId: 'angular-client',
  },
  apiBaseUrl: `http://${host}:12030/lab4-1.0-SNAPSHOT`,
  wsUrl: `http://${host}:12030/lab4-1.0-SNAPSHOT/ws`
};
