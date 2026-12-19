// this file is @generated
use super::external_destination_port_response::ExternalDestinationPortResponse;

/// One destination of a network an app may be allowed to reach.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ExternalDestinationResponse {
    pub cidr: String,

    pub description: String,

    pub name: String,

    pub ports: Vec<ExternalDestinationPortResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExternalDestinationResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cidr: impl Into<String>,
        description: impl Into<String>,
        name: impl Into<String>,
        ports: Vec<ExternalDestinationPortResponse>,
    ) -> Self {
        Self {
            cidr: cidr.into(),
            description: description.into(),
            name: name.into(),
            ports,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ExternalDestinationResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("cidr")?;
        let field_1 = fields.required("description")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.required("ports")?;
        let rest = fields.rest()?;
        Ok(Self {
            cidr: field_0,
            description: field_1,
            name: field_2,
            ports: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExternalDestinationResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("cidr", &self.cidr)?;
        out.put("description", &self.description)?;
        out.put("name", &self.name)?;
        out.put("ports", &self.ports)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExternalDestinationResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExternalDestinationResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
