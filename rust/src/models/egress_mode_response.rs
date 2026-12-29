// this file is @generated
use super::egress_mode_dto::EgressModeDto;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EgressModeResponse {
    pub tenant_mode: EgressModeDto,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressModeResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(tenant_mode: impl Into<EgressModeDto>) -> Self {
        Self {
            tenant_mode: tenant_mode.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EgressModeResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("tenant_mode")?;
        let rest = fields.rest()?;
        Ok(Self {
            tenant_mode: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EgressModeResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("tenant_mode", &self.tenant_mode)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EgressModeResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EgressModeResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
