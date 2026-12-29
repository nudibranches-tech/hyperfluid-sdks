// this file is @generated
use super::{
    crd_owner::CrdOwner, delete_preview_downstream::DeletePreviewDownstream,
    delete_warning::DeleteWarning,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DeletePreviewResponse {
    /// `true` when the table or schema is declared on the platform. If `false`, the delete goes
    /// straight to Trino and nothing else is removed with it.
    pub crd_present: bool,

    /// Resources that will also be affected. Empty for table deletes
    /// today; populated for schema deletes with child-table count.
    pub downstream: Vec<DeletePreviewDownstream>,

    /// Fully-qualified name of the target (`catalog.schema` or
    /// `catalog.schema.table`).
    pub fqn: String,

    pub owner: Option<CrdOwner>,

    /// Canonical unqualified name the user types in the confirm box.
    /// Emitted by the server (instead of letting the client `split(".")`
    /// the `fqn`) so identifiers with embedded dots — Trino allows
    /// `"schema.with.dots"` when quoted — don't round-trip to a garbled
    /// token the user can't physically type.
    pub short_name: String,

    /// Pre-rendered, user-facing warnings. The UI can render them
    /// directly; severity controls the color.
    pub warnings: Vec<DeleteWarning>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DeletePreviewResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        crd_present: bool,
        downstream: Vec<DeletePreviewDownstream>,
        fqn: impl Into<String>,
        short_name: impl Into<String>,
        warnings: Vec<DeleteWarning>,
    ) -> Self {
        Self {
            crd_present,
            downstream,
            fqn: fqn.into(),
            owner: None,
            short_name: short_name.into(),
            warnings,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DeletePreviewResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("crd_present")?;
        let field_1 = fields.required("downstream")?;
        let field_2 = fields.required("fqn")?;
        let field_3 = fields.optional("owner")?;
        let field_4 = fields.required("short_name")?;
        let field_5 = fields.required("warnings")?;
        let rest = fields.rest()?;
        Ok(Self {
            crd_present: field_0,
            downstream: field_1,
            fqn: field_2,
            owner: field_3,
            short_name: field_4,
            warnings: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DeletePreviewResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("crd_present", &self.crd_present)?;
        out.put("downstream", &self.downstream)?;
        out.put("fqn", &self.fqn)?;
        crate::models::codec::put_some(out, "owner", &self.owner)?;
        out.put("short_name", &self.short_name)?;
        out.put("warnings", &self.warnings)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DeletePreviewResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DeletePreviewResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
