// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="SecretsApi.CountAsync"/>.</summary>
public sealed record SecretsCountOptions
{
    /// <summary>The <c>name</c> query parameter.</summary>
    public string? Name { get; init; }

    /// <summary>The <c>tag</c> query parameter.</summary>
    public string? Tag { get; init; }

    /// <summary>
    /// Folder to count (e.g. <c>my-app/staging</c>, trailing <c>/</c> optional): only the
    /// secrets directly in it, not those of its sub-folders.
    /// </summary>
    public string? Prefix { get; init; }

    /// <summary>The <c>secret_type</c> query parameter.</summary>
    public SecretType? SecretType { get; init; }

    /// <summary>
    /// <c>user</c> counts the secrets people created; <c>platform</c> the credentials
    /// the operator provisions. Omitted = both. Same filters, same semantics
    /// as <c>list_secrets</c>'s <c>total</c>.
    /// </summary>
    public SecretOrigin? Origin { get; init; }
}
