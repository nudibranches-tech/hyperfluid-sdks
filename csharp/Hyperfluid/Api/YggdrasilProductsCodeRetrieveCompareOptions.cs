// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="YggdrasilProductsCodeApi.RetrieveCompareAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record YggdrasilProductsCodeRetrieveCompareOptions
{
    /// <summary>
    /// The commit to compare from; absent, the first parent of <c>head</c>: the commit <c>head</c> alone.
    /// </summary>
    public string? Base { get; init; }

    /// <summary>
    /// A commit or a branch.
    /// </summary>
    public required string Head { get; init; }
}
