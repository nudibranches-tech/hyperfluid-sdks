// this file is @generated
use super::{ticket_category::TicketCategory, ticket_priority::TicketPriority};

/// Opening a ticket. No `status` and no assignee by construction — both are
/// decided by the conversation and by the platform team, never by the form.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateSupportTicketRequest {
    pub body_markdown: String,

    pub category: Option<Option<TicketCategory>>,

    /// Context carried from the page the reporter was on. Everything here is
    /// shown to them on the form before the ticket is sent — the console
    /// collects nothing the customer has not seen.
    pub harbor_id: Option<Option<uuid::Uuid>>,

    pub hyperfluid_version: Option<Option<String>>,

    /// Locale of the reporter's browser, as a language tag (`fr-FR`).
    pub locale: Option<Option<String>>,

    pub priority: Option<Option<TicketPriority>>,

    pub resource_id: Option<Option<String>>,

    pub resource_kind: Option<Option<String>>,

    /// Path of the console page the reporter came from.
    pub route: Option<Option<String>>,

    pub subject: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSupportTicketRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(body_markdown: impl Into<String>, subject: impl Into<String>) -> Self {
        Self {
            body_markdown: body_markdown.into(),
            category: None,
            harbor_id: None,
            hyperfluid_version: None,
            locale: None,
            priority: None,
            resource_id: None,
            resource_kind: None,
            route: None,
            subject: subject.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `category`.
    #[must_use]
    pub fn category(mut self, category: impl Into<TicketCategory>) -> Self {
        self.category = Some(Some(category.into()));
        self
    }

    /// Sends `category` as `null`, clearing it.
    #[must_use]
    pub fn clear_category(mut self) -> Self {
        self.category = Some(None);
        self
    }

    /// Sets `harbor_id`.
    #[must_use]
    pub fn harbor_id(mut self, harbor_id: impl Into<uuid::Uuid>) -> Self {
        self.harbor_id = Some(Some(harbor_id.into()));
        self
    }

    /// Sends `harbor_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_harbor_id(mut self) -> Self {
        self.harbor_id = Some(None);
        self
    }

    /// Sets `hyperfluid_version`.
    #[must_use]
    pub fn hyperfluid_version(mut self, hyperfluid_version: impl Into<String>) -> Self {
        self.hyperfluid_version = Some(Some(hyperfluid_version.into()));
        self
    }

    /// Sends `hyperfluid_version` as `null`, clearing it.
    #[must_use]
    pub fn clear_hyperfluid_version(mut self) -> Self {
        self.hyperfluid_version = Some(None);
        self
    }

    /// Sets `locale`.
    #[must_use]
    pub fn locale(mut self, locale: impl Into<String>) -> Self {
        self.locale = Some(Some(locale.into()));
        self
    }

    /// Sends `locale` as `null`, clearing it.
    #[must_use]
    pub fn clear_locale(mut self) -> Self {
        self.locale = Some(None);
        self
    }

    /// Sets `priority`.
    #[must_use]
    pub fn priority(mut self, priority: impl Into<TicketPriority>) -> Self {
        self.priority = Some(Some(priority.into()));
        self
    }

    /// Sends `priority` as `null`, clearing it.
    #[must_use]
    pub fn clear_priority(mut self) -> Self {
        self.priority = Some(None);
        self
    }

    /// Sets `resource_id`.
    #[must_use]
    pub fn resource_id(mut self, resource_id: impl Into<String>) -> Self {
        self.resource_id = Some(Some(resource_id.into()));
        self
    }

    /// Sends `resource_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_resource_id(mut self) -> Self {
        self.resource_id = Some(None);
        self
    }

    /// Sets `resource_kind`.
    #[must_use]
    pub fn resource_kind(mut self, resource_kind: impl Into<String>) -> Self {
        self.resource_kind = Some(Some(resource_kind.into()));
        self
    }

    /// Sends `resource_kind` as `null`, clearing it.
    #[must_use]
    pub fn clear_resource_kind(mut self) -> Self {
        self.resource_kind = Some(None);
        self
    }

    /// Sets `route`.
    #[must_use]
    pub fn route(mut self, route: impl Into<String>) -> Self {
        self.route = Some(Some(route.into()));
        self
    }

    /// Sends `route` as `null`, clearing it.
    #[must_use]
    pub fn clear_route(mut self) -> Self {
        self.route = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateSupportTicketRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("body_markdown")?;
        let field_1 = fields.nullable("category")?;
        let field_2 = fields.nullable("harbor_id")?;
        let field_3 = fields.nullable("hyperfluid_version")?;
        let field_4 = fields.nullable("locale")?;
        let field_5 = fields.nullable("priority")?;
        let field_6 = fields.nullable("resource_id")?;
        let field_7 = fields.nullable("resource_kind")?;
        let field_8 = fields.nullable("route")?;
        let field_9 = fields.required("subject")?;
        let rest = fields.rest()?;
        Ok(Self {
            body_markdown: field_0,
            category: field_1,
            harbor_id: field_2,
            hyperfluid_version: field_3,
            locale: field_4,
            priority: field_5,
            resource_id: field_6,
            resource_kind: field_7,
            route: field_8,
            subject: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateSupportTicketRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("body_markdown", &self.body_markdown)?;
        crate::models::codec::put_some(out, "category", &self.category)?;
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(out, "hyperfluid_version", &self.hyperfluid_version)?;
        crate::models::codec::put_some(out, "locale", &self.locale)?;
        crate::models::codec::put_some(out, "priority", &self.priority)?;
        crate::models::codec::put_some(out, "resource_id", &self.resource_id)?;
        crate::models::codec::put_some(out, "resource_kind", &self.resource_kind)?;
        crate::models::codec::put_some(out, "route", &self.route)?;
        out.put("subject", &self.subject)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateSupportTicketRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateSupportTicketRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
