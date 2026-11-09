// this file is @generated
use super::{resource_kind::ResourceKind, unit::Unit};

/// One catalog panel offered as "alert on this panel" — everything the UI
/// needs without also shipping the PromQL template it renders from.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AlertablePanelDto {
    pub panel_id: String,

    pub resource_kind: ResourceKind,

    pub title: String,

    pub unit: Unit,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AlertablePanelDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        panel_id: impl Into<String>,
        resource_kind: impl Into<ResourceKind>,
        title: impl Into<String>,
        unit: impl Into<Unit>,
    ) -> Self {
        Self {
            panel_id: panel_id.into(),
            resource_kind: resource_kind.into(),
            title: title.into(),
            unit: unit.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AlertablePanelDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("panel_id")?;
        let field_1 = fields.required("resource_kind")?;
        let field_2 = fields.required("title")?;
        let field_3 = fields.required("unit")?;
        let rest = fields.rest()?;
        Ok(Self {
            panel_id: field_0,
            resource_kind: field_1,
            title: field_2,
            unit: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AlertablePanelDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("panel_id", &self.panel_id)?;
        out.put("resource_kind", &self.resource_kind)?;
        out.put("title", &self.title)?;
        out.put("unit", &self.unit)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AlertablePanelDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AlertablePanelDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
