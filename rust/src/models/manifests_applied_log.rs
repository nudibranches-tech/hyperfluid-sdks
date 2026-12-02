// this file is @generated

/// Audit payload for `manifests/apply`: where, how many documents ended
/// each way. The documents themselves are never recorded.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ManifestsAppliedLog {
    pub created: i32,

    /// True when nothing was created, whatever the documents were.
    pub dry_run: bool,

    pub exists: i32,

    pub harbor_id: uuid::Uuid,

    pub harbor_slug: String,

    pub refused: i32,

    pub would_create: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManifestsAppliedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created: i32,
        dry_run: bool,
        exists: i32,
        harbor_id: uuid::Uuid,
        harbor_slug: impl Into<String>,
        refused: i32,
        would_create: i32,
    ) -> Self {
        Self {
            created,
            dry_run,
            exists,
            harbor_id,
            harbor_slug: harbor_slug.into(),
            refused,
            would_create,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ManifestsAppliedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created")?;
        let field_1 = fields.required("dry_run")?;
        let field_2 = fields.required("exists")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.required("harbor_slug")?;
        let field_5 = fields.required("refused")?;
        let field_6 = fields.required("would_create")?;
        let rest = fields.rest()?;
        Ok(Self {
            created: field_0,
            dry_run: field_1,
            exists: field_2,
            harbor_id: field_3,
            harbor_slug: field_4,
            refused: field_5,
            would_create: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ManifestsAppliedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created", &self.created)?;
        out.put("dry_run", &self.dry_run)?;
        out.put("exists", &self.exists)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("harbor_slug", &self.harbor_slug)?;
        out.put("refused", &self.refused)?;
        out.put("would_create", &self.would_create)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ManifestsAppliedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ManifestsAppliedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
