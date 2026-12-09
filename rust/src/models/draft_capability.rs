// this file is @generated
use super::{
    access_entry::AccessEntry, entity::Entity, example::Example, hook::Hook, need::Need,
    screen::Screen, state_machine::StateMachine, ygg_rule::YggRule,
};

/// A capability of a drafted Spec: a feature document.
#[derive(Clone, Debug, PartialEq)]
pub struct DraftCapability {
    pub access: Option<Vec<AccessEntry>>,

    /// The data the capability keeps: its entities with their fields.
    pub entities: Option<Vec<Entity>>,

    /// Example titles, by example id.
    pub example_titles: Option<std::collections::HashMap<String, String>>,

    pub examples: Option<Vec<Example>>,

    /// Where the code enforces its rules.
    pub hooks: Option<Vec<Hook>>,

    pub needs: Option<Vec<Need>>,

    pub purpose: Option<String>,

    pub rules: Option<Vec<YggRule>>,

    /// The pages of the feature, with their states (ADR-0060 D14).
    pub screens: Option<Vec<Screen>>,

    pub slug: String,

    /// The states the records of its entities go through, at most one per entity.
    pub state_machines: Option<Vec<StateMachine>>,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftCapability {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(slug: impl Into<String>, title: impl Into<String>) -> Self {
        Self {
            access: None,
            entities: None,
            example_titles: None,
            examples: None,
            hooks: None,
            needs: None,
            purpose: None,
            rules: None,
            screens: None,
            slug: slug.into(),
            state_machines: None,
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `access`.
    #[must_use]
    pub fn access(mut self, access: impl Into<Vec<AccessEntry>>) -> Self {
        self.access = Some(access.into());
        self
    }

    /// Sets `entities`.
    #[must_use]
    pub fn entities(mut self, entities: impl Into<Vec<Entity>>) -> Self {
        self.entities = Some(entities.into());
        self
    }

    /// Sets `example_titles`.
    #[must_use]
    pub fn example_titles(
        mut self,
        example_titles: impl Into<std::collections::HashMap<String, String>>,
    ) -> Self {
        self.example_titles = Some(example_titles.into());
        self
    }

    /// Sets `examples`.
    #[must_use]
    pub fn examples(mut self, examples: impl Into<Vec<Example>>) -> Self {
        self.examples = Some(examples.into());
        self
    }

    /// Sets `hooks`.
    #[must_use]
    pub fn hooks(mut self, hooks: impl Into<Vec<Hook>>) -> Self {
        self.hooks = Some(hooks.into());
        self
    }

    /// Sets `needs`.
    #[must_use]
    pub fn needs(mut self, needs: impl Into<Vec<Need>>) -> Self {
        self.needs = Some(needs.into());
        self
    }

    /// Sets `purpose`.
    #[must_use]
    pub fn purpose(mut self, purpose: impl Into<String>) -> Self {
        self.purpose = Some(purpose.into());
        self
    }

    /// Sets `rules`.
    #[must_use]
    pub fn rules(mut self, rules: impl Into<Vec<YggRule>>) -> Self {
        self.rules = Some(rules.into());
        self
    }

    /// Sets `screens`.
    #[must_use]
    pub fn screens(mut self, screens: impl Into<Vec<Screen>>) -> Self {
        self.screens = Some(screens.into());
        self
    }

    /// Sets `state_machines`.
    #[must_use]
    pub fn state_machines(mut self, state_machines: impl Into<Vec<StateMachine>>) -> Self {
        self.state_machines = Some(state_machines.into());
        self
    }
}

impl crate::models::codec::Decode for DraftCapability {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("access")?;
        let field_1 = fields.optional("entities")?;
        let field_2 = fields.optional("example_titles")?;
        let field_3 = fields.optional("examples")?;
        let field_4 = fields.optional("hooks")?;
        let field_5 = fields.optional("needs")?;
        let field_6 = fields.optional("purpose")?;
        let field_7 = fields.optional("rules")?;
        let field_8 = fields.optional("screens")?;
        let field_9 = fields.required("slug")?;
        let field_10 = fields.optional("state_machines")?;
        let field_11 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            access: field_0,
            entities: field_1,
            example_titles: field_2,
            examples: field_3,
            hooks: field_4,
            needs: field_5,
            purpose: field_6,
            rules: field_7,
            screens: field_8,
            slug: field_9,
            state_machines: field_10,
            title: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftCapability {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "access", &self.access)?;
        crate::models::codec::put_some(out, "entities", &self.entities)?;
        crate::models::codec::put_some(out, "example_titles", &self.example_titles)?;
        crate::models::codec::put_some(out, "examples", &self.examples)?;
        crate::models::codec::put_some(out, "hooks", &self.hooks)?;
        crate::models::codec::put_some(out, "needs", &self.needs)?;
        crate::models::codec::put_some(out, "purpose", &self.purpose)?;
        crate::models::codec::put_some(out, "rules", &self.rules)?;
        crate::models::codec::put_some(out, "screens", &self.screens)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::put_some(out, "state_machines", &self.state_machines)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftCapability {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftCapability {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
