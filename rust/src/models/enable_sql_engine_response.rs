// this file is @generated

/// Response for `POST /api/v1/harbors/{harbor_id}/sql-engine/enable`.
///
/// Returned immediately after the CRDs are applied; the operator reconciles
/// asynchronously. `catalog_name` is `null` when `seed_demo_catalog` was
/// `false`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EnableSqlEngineResponse {
    /// Name of the Iceberg catalog CRD that was created, or `null` when
    /// `seed_demo_catalog` was `false`.
    pub catalog_name: Option<String>,

    /// Slug of the DataDock CRD that was created.
    pub data_dock_slug: String,

    /// ADR-0048 D6/P10: set when the demo bucket name is already taken by a
    /// DIFFERENT (harbor, zone) — the slug of the harbor that actually owns
    /// it. The demo catalog is skipped (no catalog, best-effort), but the
    /// `/enable` call itself still succeeds. `null` on a clean create, or on
    /// an idempotent re-run of this harbor's own `default`-zone demo bucket.
    pub demo_bucket_conflict: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EnableSqlEngineResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_dock_slug: impl Into<String>) -> Self {
        Self {
            catalog_name: None,
            data_dock_slug: data_dock_slug.into(),
            demo_bucket_conflict: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EnableSqlEngineResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("catalog_name")?;
        let field_1 = fields.required("data_dock_slug")?;
        let field_2 = fields.optional("demo_bucket_conflict")?;
        let rest = fields.rest()?;
        Ok(Self {
            catalog_name: field_0,
            data_dock_slug: field_1,
            demo_bucket_conflict: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EnableSqlEngineResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "catalog_name", &self.catalog_name)?;
        out.put("data_dock_slug", &self.data_dock_slug)?;
        crate::models::codec::put_some(out, "demo_bucket_conflict", &self.demo_bucket_conflict)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EnableSqlEngineResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EnableSqlEngineResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
