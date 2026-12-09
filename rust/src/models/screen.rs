// this file is @generated
use super::screen_state::ScreenState;

/// A page of the product with its states (`s<n>`, shown S-n). The fields after `actions` came with
/// ADR-0060 D14: each is skipped when empty, so a v1 Screen keeps its hash and its approvals.
#[derive(Clone, Debug, PartialEq)]
pub struct Screen {
    /// `create`, `update` or a transition of the entity.
    pub actions: Option<Vec<String>>,

    /// The entity it shows, when it shows one.
    pub entity: Option<String>,

    /// Field ids of the entity.
    pub fields: Option<Vec<String>>,

    pub id: String,

    /// What is where, the emphasis, the density: at most 500 characters.
    pub look: Option<String>,

    /// Where it is in the app (`/batches/{id}`).
    pub path: Option<String>,

    pub purpose: Option<String>,

    /// The Role ids it is for.
    pub roles: Option<Vec<String>>,

    /// The Need, Example, Access and Rule ids it serves.
    pub serves: Option<Vec<String>>,

    pub states: Option<Vec<ScreenState>>,

    pub title: String,

    /// The widths it is rendered at; none written reads from its Roles' devices.
    pub widths: Option<Vec<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Screen {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: impl Into<String>, title: impl Into<String>) -> Self {
        Self {
            actions: None,
            entity: None,
            fields: None,
            id: id.into(),
            look: None,
            path: None,
            purpose: None,
            roles: None,
            serves: None,
            states: None,
            title: title.into(),
            widths: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `actions`.
    #[must_use]
    pub fn actions(mut self, actions: impl Into<Vec<String>>) -> Self {
        self.actions = Some(actions.into());
        self
    }

    /// Sets `entity`.
    #[must_use]
    pub fn entity(mut self, entity: impl Into<String>) -> Self {
        self.entity = Some(entity.into());
        self
    }

    /// Sets `fields`.
    #[must_use]
    pub fn fields(mut self, fields: impl Into<Vec<String>>) -> Self {
        self.fields = Some(fields.into());
        self
    }

    /// Sets `look`.
    #[must_use]
    pub fn look(mut self, look: impl Into<String>) -> Self {
        self.look = Some(look.into());
        self
    }

    /// Sets `path`.
    #[must_use]
    pub fn path(mut self, path: impl Into<String>) -> Self {
        self.path = Some(path.into());
        self
    }

    /// Sets `purpose`.
    #[must_use]
    pub fn purpose(mut self, purpose: impl Into<String>) -> Self {
        self.purpose = Some(purpose.into());
        self
    }

    /// Sets `roles`.
    #[must_use]
    pub fn roles(mut self, roles: impl Into<Vec<String>>) -> Self {
        self.roles = Some(roles.into());
        self
    }

    /// Sets `serves`.
    #[must_use]
    pub fn serves(mut self, serves: impl Into<Vec<String>>) -> Self {
        self.serves = Some(serves.into());
        self
    }

    /// Sets `states`.
    #[must_use]
    pub fn states(mut self, states: impl Into<Vec<ScreenState>>) -> Self {
        self.states = Some(states.into());
        self
    }

    /// Sets `widths`.
    #[must_use]
    pub fn widths(mut self, widths: impl Into<Vec<i32>>) -> Self {
        self.widths = Some(widths.into());
        self
    }
}

impl crate::models::codec::Decode for Screen {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("actions")?;
        let field_1 = fields.optional("entity")?;
        let field_2 = fields.optional("fields")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.optional("look")?;
        let field_5 = fields.optional("path")?;
        let field_6 = fields.optional("purpose")?;
        let field_7 = fields.optional("roles")?;
        let field_8 = fields.optional("serves")?;
        let field_9 = fields.optional("states")?;
        let field_10 = fields.required("title")?;
        let field_11 = fields.optional("widths")?;
        let rest = fields.rest()?;
        Ok(Self {
            actions: field_0,
            entity: field_1,
            fields: field_2,
            id: field_3,
            look: field_4,
            path: field_5,
            purpose: field_6,
            roles: field_7,
            serves: field_8,
            states: field_9,
            title: field_10,
            widths: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Screen {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "actions", &self.actions)?;
        crate::models::codec::put_some(out, "entity", &self.entity)?;
        crate::models::codec::put_some(out, "fields", &self.fields)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "look", &self.look)?;
        crate::models::codec::put_some(out, "path", &self.path)?;
        crate::models::codec::put_some(out, "purpose", &self.purpose)?;
        crate::models::codec::put_some(out, "roles", &self.roles)?;
        crate::models::codec::put_some(out, "serves", &self.serves)?;
        crate::models::codec::put_some(out, "states", &self.states)?;
        out.put("title", &self.title)?;
        crate::models::codec::put_some(out, "widths", &self.widths)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Screen {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Screen {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
