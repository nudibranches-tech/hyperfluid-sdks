// this file is @generated
use super::import_column_type::ImportColumnType;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ImportedColumn {
    pub data_type: ImportColumnType,

    /// The column name in the table.
    pub name: String,

    /// The header as it reads in the file.
    pub source_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImportedColumn {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_type: impl Into<ImportColumnType>,
        name: impl Into<String>,
        source_name: impl Into<String>,
    ) -> Self {
        Self {
            data_type: data_type.into(),
            name: name.into(),
            source_name: source_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ImportedColumn {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data_type")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("source_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            data_type: field_0,
            name: field_1,
            source_name: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ImportedColumn {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data_type", &self.data_type)?;
        out.put("name", &self.name)?;
        out.put("source_name", &self.source_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ImportedColumn {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ImportedColumn {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
