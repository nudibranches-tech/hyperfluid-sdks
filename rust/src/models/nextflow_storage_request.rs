// this file is @generated

/// The environment's shared work volume (ADR-0050 §2). Omitted fields resolve
/// to the platform defaults.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct NextflowStorageRequest {
    /// Requested size of the work volume, as a Kubernetes quantity (`500Gi`).
    /// May grow; a PATCH that would shrink it is refused with a 400.
    pub size: Option<String>,

    /// `ReadWriteMany` StorageClass. Immutable once bound: a PATCH that would
    /// change it away from an already-set value is refused with a 400.
    pub storage_class_name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowStorageRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            size: None,
            storage_class_name: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `size`.
    #[must_use]
    pub fn size(mut self, size: impl Into<String>) -> Self {
        self.size = Some(size.into());
        self
    }

    /// Sets `storage_class_name`.
    #[must_use]
    pub fn storage_class_name(mut self, storage_class_name: impl Into<String>) -> Self {
        self.storage_class_name = Some(storage_class_name.into());
        self
    }
}

impl crate::models::codec::Decode for NextflowStorageRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("size")?;
        let field_1 = fields.optional("storage_class_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            size: field_0,
            storage_class_name: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NextflowStorageRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "size", &self.size)?;
        crate::models::codec::put_some(out, "storage_class_name", &self.storage_class_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NextflowStorageRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NextflowStorageRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
