// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="YggdrasilProductsCodeApi.RetrieveDiffAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record YggdrasilProductsCodeRetrieveDiffOptions
{
    /// <summary>
    /// The commit the file is compared from; absent, the file is new at <c>head</c>.
    /// </summary>
    public string? Base { get; init; }

    /// <summary>The <c>head</c> query parameter.</summary>
    public required string Head { get; init; }

    /// <summary>
    /// From the repository root, inside the product's directory.
    /// </summary>
    public required string Path { get; init; }
}
