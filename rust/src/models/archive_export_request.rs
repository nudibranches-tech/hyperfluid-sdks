// this file is @generated
use super::archive_selection::ArchiveSelection;

#[derive(Clone, Debug, Default, PartialEq)]
pub struct ArchiveExportRequest {
    /// Staging bucket the exported archive is written to (same Harbor).
    /// Absent: the environment's transit space.
    pub destination_bucket_name: Option<Option<String>>,

    /// Defaults to `<bucket_name>.zip`.
    pub destination_file_name: Option<Option<String>>,

    /// Path within an explicit staging bucket. Refused with transit.
    pub destination_file_path: Option<Option<String>>,

    /// Prefix filtering which objects are included in the archive.
    pub prefix: Option<Option<String>>,

    pub selection: Option<Option<ArchiveSelection>>,

    /// Whether to strip the prefix from paths inside the archive.
    pub strip_prefix: Option<Option<bool>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArchiveExportRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            destination_bucket_name: None,
            destination_file_name: None,
            destination_file_path: None,
            prefix: None,
            selection: None,
            strip_prefix: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `destination_bucket_name`.
    #[must_use]
    pub fn destination_bucket_name(mut self, destination_bucket_name: impl Into<String>) -> Self {
        self.destination_bucket_name = Some(Some(destination_bucket_name.into()));
        self
    }

    /// Sends `destination_bucket_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_destination_bucket_name(mut self) -> Self {
        self.destination_bucket_name = Some(None);
        self
    }

    /// Sets `destination_file_name`.
    #[must_use]
    pub fn destination_file_name(mut self, destination_file_name: impl Into<String>) -> Self {
        self.destination_file_name = Some(Some(destination_file_name.into()));
        self
    }

    /// Sends `destination_file_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_destination_file_name(mut self) -> Self {
        self.destination_file_name = Some(None);
        self
    }

    /// Sets `destination_file_path`.
    #[must_use]
    pub fn destination_file_path(mut self, destination_file_path: impl Into<String>) -> Self {
        self.destination_file_path = Some(Some(destination_file_path.into()));
        self
    }

    /// Sends `destination_file_path` as `null`, clearing it.
    #[must_use]
    pub fn clear_destination_file_path(mut self) -> Self {
        self.destination_file_path = Some(None);
        self
    }

    /// Sets `prefix`.
    #[must_use]
    pub fn prefix(mut self, prefix: impl Into<String>) -> Self {
        self.prefix = Some(Some(prefix.into()));
        self
    }

    /// Sends `prefix` as `null`, clearing it.
    #[must_use]
    pub fn clear_prefix(mut self) -> Self {
        self.prefix = Some(None);
        self
    }

    /// Sets `selection`.
    #[must_use]
    pub fn selection(mut self, selection: impl Into<ArchiveSelection>) -> Self {
        self.selection = Some(Some(selection.into()));
        self
    }

    /// Sends `selection` as `null`, clearing it.
    #[must_use]
    pub fn clear_selection(mut self) -> Self {
        self.selection = Some(None);
        self
    }

    /// Sets `strip_prefix`.
    #[must_use]
    pub fn strip_prefix(mut self, strip_prefix: impl Into<bool>) -> Self {
        self.strip_prefix = Some(Some(strip_prefix.into()));
        self
    }

    /// Sends `strip_prefix` as `null`, clearing it.
    #[must_use]
    pub fn clear_strip_prefix(mut self) -> Self {
        self.strip_prefix = Some(None);
        self
    }
}

impl crate::models::codec::Decode for ArchiveExportRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("destination_bucket_name")?;
        let field_1 = fields.nullable("destination_file_name")?;
        let field_2 = fields.nullable("destination_file_path")?;
        let field_3 = fields.nullable("prefix")?;
        let field_4 = fields.nullable("selection")?;
        let field_5 = fields.nullable("strip_prefix")?;
        let rest = fields.rest()?;
        Ok(Self {
            destination_bucket_name: field_0,
            destination_file_name: field_1,
            destination_file_path: field_2,
            prefix: field_3,
            selection: field_4,
            strip_prefix: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArchiveExportRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "destination_bucket_name",
            &self.destination_bucket_name,
        )?;
        crate::models::codec::put_some(out, "destination_file_name", &self.destination_file_name)?;
        crate::models::codec::put_some(out, "destination_file_path", &self.destination_file_path)?;
        crate::models::codec::put_some(out, "prefix", &self.prefix)?;
        crate::models::codec::put_some(out, "selection", &self.selection)?;
        crate::models::codec::put_some(out, "strip_prefix", &self.strip_prefix)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArchiveExportRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArchiveExportRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
