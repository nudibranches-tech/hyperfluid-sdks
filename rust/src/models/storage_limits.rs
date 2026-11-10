// this file is @generated

/// Granular volume limits of an organization: on a plan
/// (`quota_profiles.storage_limits`) and, merged per key on top of it, in the
/// org's `custom_limits.storage_limits`. GiB values, `-1` = unlimited.
///
/// Backend keys are backend ids (DNS-1123 labels). A key naming no backend of
/// this cluster is inert: a plan is platform-wide. Product keys are the D5
/// product names; only [`VolumeProduct::COUNTED`] products are accepted.
#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct StorageLimits {
    /// GiB per backend id, every counted product together.
    pub by_backend: Option<std::collections::HashMap<String, i64>>,

    /// GiB per product on one backend: `{ backend: { product: GiB } }`.
    pub by_backend_product:
        Option<std::collections::HashMap<String, std::collections::HashMap<String, i64>>>,

    /// GiB per product, every backend together.
    pub by_product: Option<std::collections::HashMap<String, i64>>,

    /// Largest single volume, in GiB (no instance/replica multiplier).
    pub max_volume_gb: Option<i64>,

    /// Number of volumes (each instance, broker or per-replica claim counts).
    pub max_volumes: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StorageLimits {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            by_backend: None,
            by_backend_product: None,
            by_product: None,
            max_volume_gb: None,
            max_volumes: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StorageLimits {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("by_backend")?;
        let field_1 = fields.optional("by_backend_product")?;
        let field_2 = fields.optional("by_product")?;
        let field_3 = fields.optional("max_volume_gb")?;
        let field_4 = fields.optional("max_volumes")?;
        let rest = fields.rest()?;
        Ok(Self {
            by_backend: field_0,
            by_backend_product: field_1,
            by_product: field_2,
            max_volume_gb: field_3,
            max_volumes: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StorageLimits {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "by_backend", &self.by_backend)?;
        crate::models::codec::put_some(out, "by_backend_product", &self.by_backend_product)?;
        crate::models::codec::put_some(out, "by_product", &self.by_product)?;
        crate::models::codec::put_some(out, "max_volume_gb", &self.max_volume_gb)?;
        crate::models::codec::put_some(out, "max_volumes", &self.max_volumes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StorageLimits {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StorageLimits {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
