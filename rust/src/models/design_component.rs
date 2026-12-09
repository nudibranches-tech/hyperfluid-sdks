// this file is @generated
use super::component_origin::ComponentOrigin;

/// A component observed in the renders (`data-ygg-component`): a fact, never written by a person.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DesignComponent {
    /// As the marker says it (`data-table@1.0`, `product/activity-gauge`).
    pub marker: String,

    pub name: String,

    pub origin: ComponentOrigin,

    pub version: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DesignComponent {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        marker: impl Into<String>,
        name: impl Into<String>,
        origin: impl Into<ComponentOrigin>,
    ) -> Self {
        Self {
            marker: marker.into(),
            name: name.into(),
            origin: origin.into(),
            version: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DesignComponent {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("marker")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("origin")?;
        let field_3 = fields.optional("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            marker: field_0,
            name: field_1,
            origin: field_2,
            version: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DesignComponent {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("marker", &self.marker)?;
        out.put("name", &self.name)?;
        out.put("origin", &self.origin)?;
        crate::models::codec::put_some(out, "version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DesignComponent {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DesignComponent {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
