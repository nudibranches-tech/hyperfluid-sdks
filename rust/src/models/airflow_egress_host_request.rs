// this file is @generated

/// One custom egress host: a public host name or IP literal, and the TCP
/// ports task pods may open to it.
#[derive(Clone, Debug, PartialEq)]
pub struct AirflowEgressHostRequest {
    /// A public host name or a public IP literal, without scheme, user, port
    /// or path. Wildcards are refused.
    pub host: String,

    /// 1 to 5 distinct TCP ports (1-65535), no ranges.
    pub ports: Vec<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AirflowEgressHostRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(host: impl Into<String>, ports: Vec<i64>) -> Self {
        Self {
            host: host.into(),
            ports,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AirflowEgressHostRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("host")?;
        let field_1 = fields.required("ports")?;
        let rest = fields.rest()?;
        Ok(Self {
            host: field_0,
            ports: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AirflowEgressHostRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("host", &self.host)?;
        out.put("ports", &self.ports)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AirflowEgressHostRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AirflowEgressHostRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
