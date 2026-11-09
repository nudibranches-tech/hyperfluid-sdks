// this file is @generated

/// One install-time custom domain and the public app that serves it.
#[derive(Clone, Debug, PartialEq)]
pub struct AppInstanceCustomDomain {
    /// Template component name of a public ContainerApp (one declaring
    /// `network.host`).
    pub component: String,

    /// FQDN the org has verified, e.g. `git.acme.com`.
    pub fqdn: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AppInstanceCustomDomain {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(component: impl Into<String>, fqdn: impl Into<String>) -> Self {
        Self {
            component: component.into(),
            fqdn: fqdn.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AppInstanceCustomDomain {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("component")?;
        let field_1 = fields.required("fqdn")?;
        let rest = fields.rest()?;
        Ok(Self {
            component: field_0,
            fqdn: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AppInstanceCustomDomain {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("component", &self.component)?;
        out.put("fqdn", &self.fqdn)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AppInstanceCustomDomain {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AppInstanceCustomDomain {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
