// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="SecretsApi.ListAsync"/>.</summary>
public sealed record SecretsListOptions
{
    /// <summary>The <c>name</c> query parameter.</summary>
    public string? Name { get; init; }

    /// <summary>The <c>tag</c> query parameter.</summary>
    public string? Tag { get; init; }

    /// <summary>
    /// Folder to list (e.g. <c>my-app/staging</c>, trailing <c>/</c> optional): only the
    /// secrets directly in it; its sub-folders come back as <c>common_prefixes</c>.
    /// </summary>
    public string? Prefix { get; init; }

    /// <summary>The <c>secret_type</c> query parameter.</summary>
    public SecretType? SecretType { get; init; }

    /// <summary>
    /// <c>user</c> keeps the secrets people created; <c>platform</c> keeps the
    /// credentials the operator provisions for platform services (DBaaS, Ceph,
    /// KV cache, mail). Omitted = both.
    /// </summary>
    public SecretOrigin? Origin { get; init; }

    /// <summary>The <c>limit</c> query parameter.</summary>
    public long? Limit { get; init; }

    /// <summary>The <c>offset</c> query parameter.</summary>
    public long? Offset { get; init; }
}
