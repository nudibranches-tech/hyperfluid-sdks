// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct LaunchNextflowRunRequestBody {
    /// Delete intermediate work files when the run succeeds.
    pub cleanup: Option<Option<bool>>,

    /// The run's name (also the `NextflowRun` CR name). When omitted, one is
    /// generated from the pipeline's repository slug plus a short random
    /// suffix.
    pub name: Option<Option<String>>,

    /// Pipeline parameters as a JSON object, passed with `-params-file`.
    pub params: Option<Option<String>>,

    /// A hosted-project shorthand (`nf-core/rnaseq`) or an `https://`
    /// repository URL.
    pub pipeline: String,

    /// Config profiles (`-profile`).
    pub profiles: Option<Vec<String>>,

    /// A finished run of the same environment to resume (`-resume`). Must
    /// name a run in a terminal phase with a session id.
    pub resume_from: Option<Option<String>>,

    /// Branch, tag or commit (`-r`). Omitted runs the default branch.
    pub revision: Option<Option<String>>,

    /// Wall-clock ceiling of the head, in minutes. Omitted resolves to the
    /// platform default.
    pub timeout_minutes: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LaunchNextflowRunRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(pipeline: impl Into<String>) -> Self {
        Self {
            cleanup: None,
            name: None,
            params: None,
            pipeline: pipeline.into(),
            profiles: None,
            resume_from: None,
            revision: None,
            timeout_minutes: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `cleanup`.
    #[must_use]
    pub fn cleanup(mut self, cleanup: impl Into<bool>) -> Self {
        self.cleanup = Some(Some(cleanup.into()));
        self
    }

    /// Sends `cleanup` as `null`, clearing it.
    #[must_use]
    pub fn clear_cleanup(mut self) -> Self {
        self.cleanup = Some(None);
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

    /// Sets `params`.
    #[must_use]
    pub fn params(mut self, params: impl Into<String>) -> Self {
        self.params = Some(Some(params.into()));
        self
    }

    /// Sends `params` as `null`, clearing it.
    #[must_use]
    pub fn clear_params(mut self) -> Self {
        self.params = Some(None);
        self
    }

    /// Sets `profiles`.
    #[must_use]
    pub fn profiles(mut self, profiles: impl Into<Vec<String>>) -> Self {
        self.profiles = Some(profiles.into());
        self
    }

    /// Sets `resume_from`.
    #[must_use]
    pub fn resume_from(mut self, resume_from: impl Into<String>) -> Self {
        self.resume_from = Some(Some(resume_from.into()));
        self
    }

    /// Sends `resume_from` as `null`, clearing it.
    #[must_use]
    pub fn clear_resume_from(mut self) -> Self {
        self.resume_from = Some(None);
        self
    }

    /// Sets `revision`.
    #[must_use]
    pub fn revision(mut self, revision: impl Into<String>) -> Self {
        self.revision = Some(Some(revision.into()));
        self
    }

    /// Sends `revision` as `null`, clearing it.
    #[must_use]
    pub fn clear_revision(mut self) -> Self {
        self.revision = Some(None);
        self
    }

    /// Sets `timeout_minutes`.
    #[must_use]
    pub fn timeout_minutes(mut self, timeout_minutes: impl Into<i32>) -> Self {
        self.timeout_minutes = Some(Some(timeout_minutes.into()));
        self
    }

    /// Sends `timeout_minutes` as `null`, clearing it.
    #[must_use]
    pub fn clear_timeout_minutes(mut self) -> Self {
        self.timeout_minutes = Some(None);
        self
    }
}

impl crate::models::codec::Decode for LaunchNextflowRunRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("cleanup")?;
        let field_1 = fields.nullable("name")?;
        let field_2 = fields.nullable("params")?;
        let field_3 = fields.required("pipeline")?;
        let field_4 = fields.optional("profiles")?;
        let field_5 = fields.nullable("resume_from")?;
        let field_6 = fields.nullable("revision")?;
        let field_7 = fields.nullable("timeout_minutes")?;
        let rest = fields.rest()?;
        Ok(Self {
            cleanup: field_0,
            name: field_1,
            params: field_2,
            pipeline: field_3,
            profiles: field_4,
            resume_from: field_5,
            revision: field_6,
            timeout_minutes: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LaunchNextflowRunRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cleanup", &self.cleanup)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        crate::models::codec::put_some(out, "params", &self.params)?;
        out.put("pipeline", &self.pipeline)?;
        crate::models::codec::put_some(out, "profiles", &self.profiles)?;
        crate::models::codec::put_some(out, "resume_from", &self.resume_from)?;
        crate::models::codec::put_some(out, "revision", &self.revision)?;
        crate::models::codec::put_some(out, "timeout_minutes", &self.timeout_minutes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LaunchNextflowRunRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LaunchNextflowRunRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
