// this file is @generated
use super::data_dock_search_filter_operator::DataDockSearchFilterOperator;

/// A condition on one column that a result must meet, besides matching the
/// query. The column does not have to be one of `columns`.
#[derive(Clone, Debug, PartialEq)]
pub struct DataDockSearchFilter {
    /// Name of a column of the searched table.
    pub column: String,

    pub operator: DataDockSearchFilterOperator,

    pub value: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDockSearchFilter {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        column: impl Into<String>,
        operator: impl Into<DataDockSearchFilterOperator>,
        value: impl Into<String>,
    ) -> Self {
        Self {
            column: column.into(),
            operator: operator.into(),
            value: value.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DataDockSearchFilter {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("column")?;
        let field_1 = fields.required("operator")?;
        let field_2 = fields.required("value")?;
        let rest = fields.rest()?;
        Ok(Self {
            column: field_0,
            operator: field_1,
            value: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DataDockSearchFilter {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("column", &self.column)?;
        out.put("operator", &self.operator)?;
        out.put("value", &self.value)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DataDockSearchFilter {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DataDockSearchFilter {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
