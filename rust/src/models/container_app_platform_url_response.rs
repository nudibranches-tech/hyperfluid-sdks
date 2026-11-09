// this file is @generated

/// Where the platform serves an app of a given name in a given harbor.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ContainerAppPlatformUrlResponse {
    /// The hostname under the platform apps base domain. `None` when the
    /// platform has not published its apps base domain to the console: the app
    /// still gets a platform route, but its name is only known once the
    /// operator reports it in `status.endpoint`.
    pub fqdn: Option<String>,

    /// The `spec.network.host` label the app would be created with.
    pub host: String,

    /// `https://<fqdn>` — the URL the app answers on with no custom domain.
    /// `None` iff `fqdn` is.
    pub url: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppPlatformUrlResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(host: impl Into<String>) -> Self {
        Self {
            fqdn: None,
            host: host.into(),
            url: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ContainerAppPlatformUrlResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("fqdn")?;
        let field_1 = fields.required("host")?;
        let field_2 = fields.optional("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            fqdn: field_0,
            host: field_1,
            url: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ContainerAppPlatformUrlResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "fqdn", &self.fqdn)?;
        out.put("host", &self.host)?;
        crate::models::codec::put_some(out, "url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContainerAppPlatformUrlResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContainerAppPlatformUrlResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
