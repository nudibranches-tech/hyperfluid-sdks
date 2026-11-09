// this file is @generated
use super::open_data_column_response::OpenDataColumnResponse;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OpenDataDatasetResponse {
    pub columns: Vec<OpenDataColumnResponse>,

    pub csv_delimiter: String,

    pub description: String,

    pub estimated_size_mb: i32,

    pub id: String,

    pub license: String,

    pub name: String,

    pub provider: String,

    pub update_frequency: String,

    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OpenDataDatasetResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        columns: Vec<OpenDataColumnResponse>,
        csv_delimiter: impl Into<String>,
        description: impl Into<String>,
        estimated_size_mb: i32,
        id: impl Into<String>,
        license: impl Into<String>,
        name: impl Into<String>,
        provider: impl Into<String>,
        update_frequency: impl Into<String>,
        url: impl Into<String>,
    ) -> Self {
        Self {
            columns,
            csv_delimiter: csv_delimiter.into(),
            description: description.into(),
            estimated_size_mb,
            id: id.into(),
            license: license.into(),
            name: name.into(),
            provider: provider.into(),
            update_frequency: update_frequency.into(),
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OpenDataDatasetResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("columns")?;
        let field_1 = fields.required("csv_delimiter")?;
        let field_2 = fields.required("description")?;
        let field_3 = fields.required("estimated_size_mb")?;
        let field_4 = fields.required("id")?;
        let field_5 = fields.required("license")?;
        let field_6 = fields.required("name")?;
        let field_7 = fields.required("provider")?;
        let field_8 = fields.required("update_frequency")?;
        let field_9 = fields.required("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            columns: field_0,
            csv_delimiter: field_1,
            description: field_2,
            estimated_size_mb: field_3,
            id: field_4,
            license: field_5,
            name: field_6,
            provider: field_7,
            update_frequency: field_8,
            url: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OpenDataDatasetResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("columns", &self.columns)?;
        out.put("csv_delimiter", &self.csv_delimiter)?;
        out.put("description", &self.description)?;
        out.put("estimated_size_mb", &self.estimated_size_mb)?;
        out.put("id", &self.id)?;
        out.put("license", &self.license)?;
        out.put("name", &self.name)?;
        out.put("provider", &self.provider)?;
        out.put("update_frequency", &self.update_frequency)?;
        out.put("url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OpenDataDatasetResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OpenDataDatasetResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
