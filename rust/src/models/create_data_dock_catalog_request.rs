// this file is @generated
use super::{data_dock_catalog_kind::DataDockCatalogKind, workload_egress::WorkloadEgress};

/// Request body for `POST /api/v1/data-docks/{data_dock_id}/catalogs`.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateDataDockCatalogRequest {
    /// `HFBucket` name that backs the Iceberg warehouse. Required when
    /// `kind = Iceberg`; ignored for all other kinds.
    pub bucket_name: Option<Option<String>>,

    /// Organization secret holding the JSON credential bundle for a catalog
    /// pointing at an **external** system. Required for every connector kind
    /// the registry has a descriptor for, unless the kind is `Postgresql` and
    /// `managed_postgresql_user_id` is given instead.
    pub connection_secret_name: Option<Option<String>>,

    pub egress: Option<Option<WorkloadEgress>>,

    pub kind: DataDockCatalogKind,

    /// Managed PostgreSQL user whose credentials back the catalog. Valid
    /// **only** when `kind = Postgresql`, where it is one of the two accepted
    /// credential sources (the other being `connection_secret_name`); passing
    /// it for any other kind is a 400 rather than being ignored, so a
    /// mistargeted request fails loudly instead of silently producing an
    /// unconfigured catalog.
    pub managed_postgresql_user_id: Option<Option<uuid::Uuid>>,

    /// Catalog name, an RFC1123 DNS label: lowercase alphanumeric + hyphens, no
    /// leading/trailing hyphens, ≤ 63 characters.
    pub name: String,

    /// Create the `bronze`, `silver` and `gold` medallion schemas once the
    /// catalog is Ready (`false` when absent). Iceberg only: `true` for any
    /// other kind is a 400.
    pub scaffold_medallion_schemas: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateDataDockCatalogRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<DataDockCatalogKind>, name: impl Into<String>) -> Self {
        Self {
            bucket_name: None,
            connection_secret_name: None,
            egress: None,
            kind: kind.into(),
            managed_postgresql_user_id: None,
            name: name.into(),
            scaffold_medallion_schemas: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `bucket_name`.
    #[must_use]
    pub fn bucket_name(mut self, bucket_name: impl Into<String>) -> Self {
        self.bucket_name = Some(Some(bucket_name.into()));
        self
    }

    /// Sends `bucket_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_bucket_name(mut self) -> Self {
        self.bucket_name = Some(None);
        self
    }

    /// Sets `connection_secret_name`.
    #[must_use]
    pub fn connection_secret_name(mut self, connection_secret_name: impl Into<String>) -> Self {
        self.connection_secret_name = Some(Some(connection_secret_name.into()));
        self
    }

    /// Sends `connection_secret_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_connection_secret_name(mut self) -> Self {
        self.connection_secret_name = Some(None);
        self
    }

    /// Sets `egress`.
    #[must_use]
    pub fn egress(mut self, egress: impl Into<WorkloadEgress>) -> Self {
        self.egress = Some(Some(egress.into()));
        self
    }

    /// Sends `egress` as `null`, clearing it.
    #[must_use]
    pub fn clear_egress(mut self) -> Self {
        self.egress = Some(None);
        self
    }

    /// Sets `managed_postgresql_user_id`.
    #[must_use]
    pub fn managed_postgresql_user_id(
        mut self,
        managed_postgresql_user_id: impl Into<uuid::Uuid>,
    ) -> Self {
        self.managed_postgresql_user_id = Some(Some(managed_postgresql_user_id.into()));
        self
    }

    /// Sends `managed_postgresql_user_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_managed_postgresql_user_id(mut self) -> Self {
        self.managed_postgresql_user_id = Some(None);
        self
    }

    /// Sets `scaffold_medallion_schemas`.
    #[must_use]
    pub fn scaffold_medallion_schemas(
        mut self,
        scaffold_medallion_schemas: impl Into<bool>,
    ) -> Self {
        self.scaffold_medallion_schemas = Some(scaffold_medallion_schemas.into());
        self
    }
}

impl crate::models::codec::Decode for CreateDataDockCatalogRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("bucket_name")?;
        let field_1 = fields.nullable("connection_secret_name")?;
        let field_2 = fields.nullable("egress")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.nullable("managed_postgresql_user_id")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.optional("scaffold_medallion_schemas")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            connection_secret_name: field_1,
            egress: field_2,
            kind: field_3,
            managed_postgresql_user_id: field_4,
            name: field_5,
            scaffold_medallion_schemas: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateDataDockCatalogRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "bucket_name", &self.bucket_name)?;
        crate::models::codec::put_some(
            out,
            "connection_secret_name",
            &self.connection_secret_name,
        )?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(
            out,
            "managed_postgresql_user_id",
            &self.managed_postgresql_user_id,
        )?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(
            out,
            "scaffold_medallion_schemas",
            &self.scaffold_medallion_schemas,
        )?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateDataDockCatalogRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateDataDockCatalogRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
