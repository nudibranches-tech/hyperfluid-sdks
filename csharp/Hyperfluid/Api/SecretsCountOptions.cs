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
    /// Filter secrets whose name starts with this prefix (e.g. <c>my-app/staging/</c>).
    /// </summary>
    public string? Prefix { get; init; }
}
