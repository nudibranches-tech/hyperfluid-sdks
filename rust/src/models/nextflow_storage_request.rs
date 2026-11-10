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

    /// Volume backend (a `VolumeBackend` id, from
    /// `GET /organizations/{id}/volume-backends?product=NextflowWork`) for the
    /// work volume, which needs `ReadWriteMany`. Omitted, the platform
    /// resolves the default at reconcile time and nothing is stored. Mutually
    /// exclusive with `storage_class_name`; `403` when the backend is not
    /// granted to the environment, `422` when it is not ready or is not
    /// `ReadWriteMany`. Never returned: reads show the effective backend.
    pub volume_backend: Option<String>,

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
            volume_backend: None,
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

    /// Sets `volume_backend`.
    #[must_use]
    pub fn volume_backend(mut self, volume_backend: impl Into<String>) -> Self {
        self.volume_backend = Some(volume_backend.into());
        self
    }
}

impl crate::models::codec::Decode for NextflowStorageRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("size")?;
        let field_1 = fields.optional("storage_class_name")?;
        let field_2 = fields.optional("volume_backend")?;
        let rest = fields.rest()?;
        Ok(Self {
            size: field_0,
            storage_class_name: field_1,
            volume_backend: field_2,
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
        crate::models::codec::put_some(out, "volume_backend", &self.volume_backend)?;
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
