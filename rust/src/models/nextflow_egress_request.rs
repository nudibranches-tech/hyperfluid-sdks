// this file is @generated

/// Egress an environment's head and tasks are granted **on top of** the fixed
/// platform baseline (DNS, the API server, the object store, the platform
/// pipeline-source list). The baseline is not editable and never appears here.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct NextflowEgressRequest {
    /// Names of the harbor's egress allow-lists to attach.
    pub allowlists: Option<Vec<String>>,

    /// Public FQDNs the head and tasks may reach on 443 (`example.com`,
    /// `*.example.org`). No IP literals, no bare wildcards.
    pub fqdns: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowEgressRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            allowlists: None,
            fqdns: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allowlists`.
    #[must_use]
    pub fn allowlists(mut self, allowlists: impl Into<Vec<String>>) -> Self {
        self.allowlists = Some(allowlists.into());
        self
    }

    /// Sets `fqdns`.
    #[must_use]
    pub fn fqdns(mut self, fqdns: impl Into<Vec<String>>) -> Self {
        self.fqdns = Some(fqdns.into());
        self
    }
}

impl crate::models::codec::Decode for NextflowEgressRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("allowlists")?;
        let field_1 = fields.optional("fqdns")?;
        let rest = fields.rest()?;
        Ok(Self {
            allowlists: field_0,
            fqdns: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NextflowEgressRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "allowlists", &self.allowlists)?;
        crate::models::codec::put_some(out, "fqdns", &self.fqdns)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NextflowEgressRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NextflowEgressRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
