// this file is @generated
use super::{
    draft_answer::DraftAnswer, draft_focus::DraftFocus, draft_spec::DraftSpec,
    file_summary::FileSummary,
};

/// What the browser sends to draft a Spec.
#[derive(Clone, Debug, PartialEq)]
pub struct DraftRequest {
    /// What the person answered to the questions of the first draft, and anything they added.
    pub answers: Option<Vec<DraftAnswer>>,

    pub current: Option<Option<DraftSpec>>,

    pub file: Option<Option<FileSummary>>,

    pub focus: Option<Option<DraftFocus>>,

    /// The product's name, when they gave one.
    pub name: Option<Option<String>>,

    /// The group the product goes in.
    pub parent_id: Option<Option<uuid::Uuid>>,

    /// What the person wants, in their words (at most 4000 characters).
    pub sentence: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(sentence: impl Into<String>) -> Self {
        Self {
            answers: None,
            current: None,
            file: None,
            focus: None,
            name: None,
            parent_id: None,
            sentence: sentence.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `answers`.
    #[must_use]
    pub fn answers(mut self, answers: impl Into<Vec<DraftAnswer>>) -> Self {
        self.answers = Some(answers.into());
        self
    }

    /// Sets `current`.
    #[must_use]
    pub fn current(mut self, current: impl Into<DraftSpec>) -> Self {
        self.current = Some(Some(current.into()));
        self
    }

    /// Sends `current` as `null`, clearing it.
    #[must_use]
    pub fn clear_current(mut self) -> Self {
        self.current = Some(None);
        self
    }

    /// Sets `file`.
    #[must_use]
    pub fn file(mut self, file: impl Into<FileSummary>) -> Self {
        self.file = Some(Some(file.into()));
        self
    }

    /// Sends `file` as `null`, clearing it.
    #[must_use]
    pub fn clear_file(mut self) -> Self {
        self.file = Some(None);
        self
    }

    /// Sets `focus`.
    #[must_use]
    pub fn focus(mut self, focus: impl Into<DraftFocus>) -> Self {
        self.focus = Some(Some(focus.into()));
        self
    }

    /// Sends `focus` as `null`, clearing it.
    #[must_use]
    pub fn clear_focus(mut self) -> Self {
        self.focus = Some(None);
        self
    }

    /// Sets `name`.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(Some(name.into()));
        self
    }

    /// Sends `name` as `null`, clearing it.
    #[must_use]
    pub fn clear_name(mut self) -> Self {
        self.name = Some(None);
        self
    }

    /// Sets `parent_id`.
    #[must_use]
    pub fn parent_id(mut self, parent_id: impl Into<uuid::Uuid>) -> Self {
        self.parent_id = Some(Some(parent_id.into()));
        self
    }

    /// Sends `parent_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_parent_id(mut self) -> Self {
        self.parent_id = Some(None);
        self
    }
}

impl crate::models::codec::Decode for DraftRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("answers")?;
        let field_1 = fields.nullable("current")?;
        let field_2 = fields.nullable("file")?;
        let field_3 = fields.nullable("focus")?;
        let field_4 = fields.nullable("name")?;
        let field_5 = fields.nullable("parent_id")?;
        let field_6 = fields.required("sentence")?;
        let rest = fields.rest()?;
        Ok(Self {
            answers: field_0,
            current: field_1,
            file: field_2,
            focus: field_3,
            name: field_4,
            parent_id: field_5,
            sentence: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "answers", &self.answers)?;
        crate::models::codec::put_some(out, "current", &self.current)?;
        crate::models::codec::put_some(out, "file", &self.file)?;
        crate::models::codec::put_some(out, "focus", &self.focus)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        crate::models::codec::put_some(out, "parent_id", &self.parent_id)?;
        out.put("sentence", &self.sentence)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
