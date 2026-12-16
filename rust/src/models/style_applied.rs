// this file is @generated
use super::change_ref::ChangeRef;

/// What `POST …/style/apply` answers: the Change that carries the Style (201), or the open one
/// of the same version (200, `created: false`).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct StyleApplied {
    /// The Build queued for the Change's head; `None` for an open Change that already had one.
    pub build_id: Option<uuid::Uuid>,

    pub change: ChangeRef,

    pub created: bool,

    /// The product was on Yggdrasil UI 1.0 and moves to 1.1 in the same Change.
    pub ui_upgraded: bool,

    pub version: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StyleApplied {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(change: ChangeRef, created: bool, ui_upgraded: bool, version: i32) -> Self {
        Self {
            build_id: None,
            change,
            created,
            ui_upgraded,
            version,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StyleApplied {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("build_id")?;
        let field_1 = fields.required("change")?;
        let field_2 = fields.required("created")?;
        let field_3 = fields.required("ui_upgraded")?;
        let field_4 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            build_id: field_0,
            change: field_1,
            created: field_2,
            ui_upgraded: field_3,
            version: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StyleApplied {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "build_id", &self.build_id)?;
        out.put("change", &self.change)?;
        out.put("created", &self.created)?;
        out.put("ui_upgraded", &self.ui_upgraded)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StyleApplied {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StyleApplied {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
