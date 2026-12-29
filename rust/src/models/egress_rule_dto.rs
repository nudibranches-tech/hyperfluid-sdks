// this file is @generated
use super::egress_port_dto::EgressPortDto;

#[derive(Clone, Debug, Default, PartialEq)]
pub struct EgressRuleDto {
    /// An IPv4 or IPv6 CIDR outside the cluster's own ranges.
    pub cidr: Option<String>,

    pub description: Option<String>,

    /// `example.com`, `*.example.com` (one label) or `**.example.com` (any depth).
    pub host: Option<String>,

    /// Required: at least one entry. Each entry is one item of a list.
    pub ports: Option<Vec<EgressPortDto>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressRuleDto {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            cidr: None,
            description: None,
            host: None,
            ports: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `cidr`.
    #[must_use]
    pub fn cidr(mut self, cidr: impl Into<String>) -> Self {
        self.cidr = Some(cidr.into());
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `host`.
    #[must_use]
    pub fn host(mut self, host: impl Into<String>) -> Self {
        self.host = Some(host.into());
        self
    }

    /// Sets `ports`.
    #[must_use]
    pub fn ports(mut self, ports: impl Into<Vec<EgressPortDto>>) -> Self {
        self.ports = Some(ports.into());
        self
    }
}

impl crate::models::codec::Decode for EgressRuleDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cidr")?;
        let field_1 = fields.optional("description")?;
        let field_2 = fields.optional("host")?;
        let field_3 = fields.optional("ports")?;
        let rest = fields.rest()?;
        Ok(Self {
            cidr: field_0,
            description: field_1,
            host: field_2,
            ports: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EgressRuleDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cidr", &self.cidr)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "host", &self.host)?;
        crate::models::codec::put_some(out, "ports", &self.ports)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EgressRuleDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EgressRuleDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
