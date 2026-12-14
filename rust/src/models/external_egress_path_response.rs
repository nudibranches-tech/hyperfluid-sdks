// this file is @generated

/// One custom egress host's path, as the operator rendered it: open or
/// closed, and why (`EgressOpen`, `DisabledBySecurityRule`,
/// `SecurityRuleUnknown`, `ClusterAddress`, `NodeAddress`,
/// `ClusterAddressesUnknown`, `TaskNamespacePending`, `HostRefused`,
/// `PortsRefused`, `DuplicateHost`).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ExternalEgressPathResponse {
    pub host: String,

    pub open: bool,

    pub ports: Vec<i32>,

    pub reason: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExternalEgressPathResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        host: impl Into<String>,
        open: bool,
        ports: Vec<i32>,
        reason: impl Into<String>,
    ) -> Self {
        Self {
            host: host.into(),
            open,
            ports,
            reason: reason.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ExternalEgressPathResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("host")?;
        let field_1 = fields.required("open")?;
        let field_2 = fields.required("ports")?;
        let field_3 = fields.required("reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            host: field_0,
            open: field_1,
            ports: field_2,
            reason: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExternalEgressPathResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("host", &self.host)?;
        out.put("open", &self.open)?;
        out.put("ports", &self.ports)?;
        out.put("reason", &self.reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExternalEgressPathResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExternalEgressPathResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
