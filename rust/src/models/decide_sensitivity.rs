// this file is @generated

/// When a columns-mode scan raises the table's sensitivity.
///
/// `PartialEq` only, like the `f64` it holds; the executor's step arguments
/// write their `Eq` by hand, which holds because [`validate_decide_questions`]
/// refuses a non-finite threshold.
#[derive(Clone, Debug, PartialEq)]
pub struct DecideSensitivity {
    /// `public`, `internal`, `confidential` or `restricted`.
    pub level: String,

    /// Absent means 0.5.
    pub min_probability: Option<f64>,

    /// Id of a `noul` question; a column passes when its `yes` probability
    /// reaches `min_probability`.
    pub question: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DecideSensitivity {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(level: impl Into<String>, question: impl Into<String>) -> Self {
        Self {
            level: level.into(),
            min_probability: None,
            question: question.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `min_probability`.
    #[must_use]
    pub fn min_probability(mut self, min_probability: impl Into<f64>) -> Self {
        self.min_probability = Some(min_probability.into());
        self
    }
}

impl crate::models::codec::Decode for DecideSensitivity {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("level")?;
        let field_1 = fields.optional("min_probability")?;
        let field_2 = fields.required("question")?;
        let rest = fields.rest()?;
        Ok(Self {
            level: field_0,
            min_probability: field_1,
            question: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DecideSensitivity {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("level", &self.level)?;
        crate::models::codec::put_some(out, "min_probability", &self.min_probability)?;
        out.put("question", &self.question)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DecideSensitivity {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DecideSensitivity {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
