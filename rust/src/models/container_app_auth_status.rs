// this file is @generated

/// Records the OIDC client the operator provisioned for a container app.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ContainerAppAuthStatus {
    /// `client_id` of the Keycloak client this app uses: `ca_<harbor>_<app>`, or a
    /// recorded `ca-<app>`, kept while no older app of another harbor records it.
    pub client_id: String,

    /// Organization realm the client lives in, or the pool id when the app
    /// signs in through a user pool.
    pub realm: String,

    /// The `UserPool` the app signs in through; absent for the organization
    /// realm. Its client is the app's owned `UserPoolClient`, not a Keycloak
    /// client of the platform.
    pub user_pool: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppAuthStatus {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(client_id: impl Into<String>, realm: impl Into<String>) -> Self {
        Self {
            client_id: client_id.into(),
            realm: realm.into(),
            user_pool: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ContainerAppAuthStatus {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("clientId")?;
        let field_1 = fields.required("realm")?;
        let field_2 = fields.optional("userPool")?;
        let rest = fields.rest()?;
        Ok(Self {
            client_id: field_0,
            realm: field_1,
            user_pool: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ContainerAppAuthStatus {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("clientId", &self.client_id)?;
        out.put("realm", &self.realm)?;
        crate::models::codec::put_some(out, "userPool", &self.user_pool)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContainerAppAuthStatus {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContainerAppAuthStatus {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
