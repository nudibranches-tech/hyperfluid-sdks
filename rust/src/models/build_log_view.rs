// this file is @generated
use super::log_section::LogSection;

/// A slice of a Build's kept log, by line.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BuildLogView {
    pub build_id: uuid::Uuid,

    /// The first line given (from 1).
    pub from: i32,

    pub lines: Vec<String>,

    pub sections: Vec<LogSection>,

    /// The last line given; `from - 1` when none is.
    pub to: i32,

    /// How many lines the log has.
    pub total: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BuildLogView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        build_id: uuid::Uuid,
        from: i32,
        lines: Vec<String>,
        sections: Vec<LogSection>,
        to: i32,
        total: i32,
    ) -> Self {
        Self {
            build_id,
            from,
            lines,
            sections,
            to,
            total,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BuildLogView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("build_id")?;
        let field_1 = fields.required("from")?;
        let field_2 = fields.required("lines")?;
        let field_3 = fields.required("sections")?;
        let field_4 = fields.required("to")?;
        let field_5 = fields.required("total")?;
        let rest = fields.rest()?;
        Ok(Self {
            build_id: field_0,
            from: field_1,
            lines: field_2,
            sections: field_3,
            to: field_4,
            total: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BuildLogView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("build_id", &self.build_id)?;
        out.put("from", &self.from)?;
        out.put("lines", &self.lines)?;
        out.put("sections", &self.sections)?;
        out.put("to", &self.to)?;
        out.put("total", &self.total)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BuildLogView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BuildLogView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
