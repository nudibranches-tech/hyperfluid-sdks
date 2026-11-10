// this file is @generated
use super::{rescan_scope::RescanScope, workload_kind::WorkloadKind};

#[derive(Clone, Debug, PartialEq)]
pub struct OrgRescanRequestBody {
    pub digest: Option<Option<String>>,

    pub kind: Option<Option<WorkloadKind>>,

    pub name: Option<Option<String>>,

    pub namespace: Option<Option<String>>,

    pub organization_id: Option<Option<uuid::Uuid>>,

    pub scope: RescanScope,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgRescanRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(scope: impl Into<RescanScope>) -> Self {
        Self {
            digest: None,
            kind: None,
            name: None,
            namespace: None,
            organization_id: None,
            scope: scope.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `digest`.
    #[must_use]
    pub fn digest(mut self, digest: impl Into<String>) -> Self {
        self.digest = Some(Some(digest.into()));
        self
    }

    /// Sends `digest` as `null`, clearing it.
    #[must_use]
    pub fn clear_digest(mut self) -> Self {
        self.digest = Some(None);
        self
    }

    /// Sets `kind`.
    #[must_use]
    pub fn kind(mut self, kind: impl Into<WorkloadKind>) -> Self {
        self.kind = Some(Some(kind.into()));
        self
    }

    /// Sends `kind` as `null`, clearing it.
    #[must_use]
    pub fn clear_kind(mut self) -> Self {
        self.kind = Some(None);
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

    /// Sets `namespace`.
    #[must_use]
    pub fn namespace(mut self, namespace: impl Into<String>) -> Self {
        self.namespace = Some(Some(namespace.into()));
        self
    }

    /// Sends `namespace` as `null`, clearing it.
    #[must_use]
    pub fn clear_namespace(mut self) -> Self {
        self.namespace = Some(None);
        self
    }

    /// Sets `organization_id`.
    #[must_use]
    pub fn organization_id(mut self, organization_id: impl Into<uuid::Uuid>) -> Self {
        self.organization_id = Some(Some(organization_id.into()));
        self
    }

    /// Sends `organization_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_organization_id(mut self) -> Self {
        self.organization_id = Some(None);
        self
    }
}

impl crate::models::codec::Decode for OrgRescanRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("digest")?;
        let field_1 = fields.nullable("kind")?;
        let field_2 = fields.nullable("name")?;
        let field_3 = fields.nullable("namespace")?;
        let field_4 = fields.nullable("organization_id")?;
        let field_5 = fields.required("scope")?;
        let rest = fields.rest()?;
        Ok(Self {
            digest: field_0,
            kind: field_1,
            name: field_2,
            namespace: field_3,
            organization_id: field_4,
            scope: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrgRescanRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "digest", &self.digest)?;
        crate::models::codec::put_some(out, "kind", &self.kind)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        crate::models::codec::put_some(out, "namespace", &self.namespace)?;
        crate::models::codec::put_some(out, "organization_id", &self.organization_id)?;
        out.put("scope", &self.scope)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrgRescanRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrgRescanRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
