// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="SecretsApi.ListTagsAsync"/>.</summary>
public sealed record SecretsListTagsOptions
{
    /// <summary>
    /// Folder whose secrets' tags to read (e.g. <c>my-app/staging</c>, trailing <c>/</c>
    /// optional): only the secrets directly in it, as <c>list_secrets</c> lists
    /// them. Ignored for a caller without org-wide <c>secret:read</c>, whose
    /// listing is flat.
    /// </summary>
    public string? Prefix { get; init; }

    /// <summary>The <c>secret_type</c> query parameter.</summary>
    public SecretType? SecretType { get; init; }

    /// <summary>
    /// <c>user</c>: the tags of the secrets people created; <c>platform</c>: of the
    /// credentials provisioned for platform services. Omitted = both.
    /// </summary>
    public SecretOrigin? Origin { get; init; }
}
