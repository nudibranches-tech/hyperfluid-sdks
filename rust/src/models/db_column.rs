// this file is @generated

/// A column of the database as the migrations leave it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DbColumn {
    /// The migration file that added it.
    pub added_in: String,

    pub name: String,

    /// Its declared type (`TEXT`, `INTEGER`…); absent when the migration declares none.
    pub sql_type: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DbColumn {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(added_in: impl Into<String>, name: impl Into<String>) -> Self {
        Self {
            added_in: added_in.into(),
            name: name.into(),
            sql_type: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DbColumn {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("added_in")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.optional("sql_type")?;
        let rest = fields.rest()?;
        Ok(Self {
            added_in: field_0,
            name: field_1,
            sql_type: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DbColumn {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("added_in", &self.added_in)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "sql_type", &self.sql_type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DbColumn {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DbColumn {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
