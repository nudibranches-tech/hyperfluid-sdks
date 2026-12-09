// this file is @generated
use super::change_view::ChangeView;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SpecEditResult {
    pub change: ChangeView,

    /// The edits opened a new draft.
    pub created: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SpecEditResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(change: ChangeView, created: bool) -> Self {
        Self {
            change,
            created,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SpecEditResult {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("change")?;
        let field_1 = fields.required("created")?;
        let rest = fields.rest()?;
        Ok(Self {
            change: field_0,
            created: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SpecEditResult {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("change", &self.change)?;
        out.put("created", &self.created)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SpecEditResult {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SpecEditResult {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
