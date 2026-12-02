// this file is @generated
use super::helm_conversion_object_ref::HelmConversionObjectRef;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HelmConversionLedgerEntry {
    pub note: String,

    /// `converted`, `approximated` or `not_converted`.
    pub outcome: String,

    pub source_kind: String,

    pub source_name: String,

    pub targets: Vec<HelmConversionObjectRef>,

    pub template: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HelmConversionLedgerEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        note: impl Into<String>,
        outcome: impl Into<String>,
        source_kind: impl Into<String>,
        source_name: impl Into<String>,
        targets: Vec<HelmConversionObjectRef>,
        template: impl Into<String>,
    ) -> Self {
        Self {
            note: note.into(),
            outcome: outcome.into(),
            source_kind: source_kind.into(),
            source_name: source_name.into(),
            targets,
            template: template.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HelmConversionLedgerEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("note")?;
        let field_1 = fields.required("outcome")?;
        let field_2 = fields.required("source_kind")?;
        let field_3 = fields.required("source_name")?;
        let field_4 = fields.required("targets")?;
        let field_5 = fields.required("template")?;
        let rest = fields.rest()?;
        Ok(Self {
            note: field_0,
            outcome: field_1,
            source_kind: field_2,
            source_name: field_3,
            targets: field_4,
            template: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HelmConversionLedgerEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("note", &self.note)?;
        out.put("outcome", &self.outcome)?;
        out.put("source_kind", &self.source_kind)?;
        out.put("source_name", &self.source_name)?;
        out.put("targets", &self.targets)?;
        out.put("template", &self.template)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HelmConversionLedgerEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HelmConversionLedgerEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
