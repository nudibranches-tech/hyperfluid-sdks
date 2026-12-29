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

    /// <summary>
    /// One tag to keep, the single-valued form of <c>tags</c>: a secret matches
    /// when it carries this tag or any of <c>tags</c>.
    /// </summary>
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
    /// credentials provisioned for platform services (databases, object storage,
    /// KV cache, mail). Omitted = both.
    /// </summary>
    public SecretOrigin? Origin { get; init; }

    /// <summary>The <c>limit</c> query parameter.</summary>
    public long? Limit { get; init; }

    /// <summary>The <c>offset</c> query parameter.</summary>
    public long? Offset { get; init; }

    /// <summary>
    /// Column to order the secrets by. Absent keeps the default, by name.
    /// Folders (<c>common_prefixes</c>) are not sorted by it.
    /// </summary>
    public SecretSort? Sort { get; init; }

    /// <summary>
    /// Sort direction; ignored when <c>sort</c> is absent. Defaults to <c>asc</c>.
    /// </summary>
    public SortDir? Dir { get; init; }

    /// <summary>
    /// Keep only the rows carrying at least one of these tags. Repeat the
    /// parameter for several (<c>?tags=a&amp;tags=b</c>). Absent, or only empty
    /// values: no tag filter.
    /// </summary>
    public List<string>? Tags { get; init; }
}
