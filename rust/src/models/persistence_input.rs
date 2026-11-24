// this file is @generated
use super::persistence_access::PersistenceAccess;

/// One persistent volume attached to the container.
///
/// Lifecycle is coupled to the `ContainerApp` — deleting the app deletes the
/// PVC, which in turn releases the PV per its StorageClass `reclaimPolicy`.
/// `size`, `storageClass` and `access` are immutable after creation (volume
/// expansion is out of scope for v1).
#[derive(Clone, Debug, PartialEq)]
pub struct PersistenceInput {
    pub access: Option<Option<PersistenceAccess>>,

    /// Absolute filesystem path inside the container, e.g. `/data`.
    pub mount_path: String,

    /// Logical name within the `ContainerApp`. Must be a DNS-1123 label
    /// fragment (lowercase letters, digits, hyphens; 1-50 chars; cannot start
    /// or end with a hyphen).
    pub name: String,

    /// A restore point (`GET /volume-backups`) of an app's volume to create this volume from.
    /// The restore is started before the app and holds the volume until it is done, so the app
    /// starts on the restored data. Needs `volume_backup:restore`; `400` when the volume is
    /// smaller than the point (`restore_size_bytes`) or `perReplica`, `409` when the point is
    /// not complete. Not stored in the app.
    pub restore_from: Option<Option<String>>,

    /// K8s storage quantity, e.g. `"10Gi"`, `"500Mi"`.
    pub size: String,

    /// StorageClass name. When omitted, the cluster default is used. Under
    /// the `Enforced` volume catalogue the class must belong to a backend
    /// granted to the environment (else 422); prefer `volume_backend`.
    /// Mutually exclusive with `volume_backend`.
    pub storage_class: Option<Option<String>>,

    /// Volume backend (a `VolumeBackend` id, from
    /// `GET /organizations/{id}/volume-backends`) to place the volume on.
    /// Omitted, the platform resolves the default at reconcile time and
    /// nothing is stored. Mutually exclusive with `storage_class`; `403` when
    /// the backend is not granted to the environment, `422` when it is not
    /// ready or does not serve this volume's access mode.
    pub volume_backend: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PersistenceInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        mount_path: impl Into<String>,
        name: impl Into<String>,
        size: impl Into<String>,
    ) -> Self {
        Self {
            access: None,
            mount_path: mount_path.into(),
            name: name.into(),
            restore_from: None,
            size: size.into(),
            storage_class: None,
            volume_backend: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `access`.
    #[must_use]
    pub fn access(mut self, access: impl Into<PersistenceAccess>) -> Self {
        self.access = Some(Some(access.into()));
        self
    }

    /// Sends `access` as `null`, clearing it.
    #[must_use]
    pub fn clear_access(mut self) -> Self {
        self.access = Some(None);
        self
    }

    /// Sets `restore_from`.
    #[must_use]
    pub fn restore_from(mut self, restore_from: impl Into<String>) -> Self {
        self.restore_from = Some(Some(restore_from.into()));
        self
    }

    /// Sends `restore_from` as `null`, clearing it.
    #[must_use]
    pub fn clear_restore_from(mut self) -> Self {
        self.restore_from = Some(None);
        self
    }

    /// Sets `storage_class`.
    #[must_use]
    pub fn storage_class(mut self, storage_class: impl Into<String>) -> Self {
        self.storage_class = Some(Some(storage_class.into()));
        self
    }

    /// Sends `storage_class` as `null`, clearing it.
    #[must_use]
    pub fn clear_storage_class(mut self) -> Self {
        self.storage_class = Some(None);
        self
    }

    /// Sets `volume_backend`.
    #[must_use]
    pub fn volume_backend(mut self, volume_backend: impl Into<String>) -> Self {
        self.volume_backend = Some(Some(volume_backend.into()));
        self
    }

    /// Sends `volume_backend` as `null`, clearing it.
    #[must_use]
    pub fn clear_volume_backend(mut self) -> Self {
        self.volume_backend = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PersistenceInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("access")?;
        let field_1 = fields.required("mount_path")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.nullable("restore_from")?;
        let field_4 = fields.required("size")?;
        let field_5 = fields.nullable("storage_class")?;
        let field_6 = fields.nullable("volume_backend")?;
        let rest = fields.rest()?;
        Ok(Self {
            access: field_0,
            mount_path: field_1,
            name: field_2,
            restore_from: field_3,
            size: field_4,
            storage_class: field_5,
            volume_backend: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PersistenceInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "access", &self.access)?;
        out.put("mount_path", &self.mount_path)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "restore_from", &self.restore_from)?;
        out.put("size", &self.size)?;
        crate::models::codec::put_some(out, "storage_class", &self.storage_class)?;
        crate::models::codec::put_some(out, "volume_backend", &self.volume_backend)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PersistenceInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PersistenceInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
