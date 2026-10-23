// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="BucketsObjectsApi.DeletePrefixAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record BucketsObjectsDeletePrefixOptions
{
    /// <summary>
    /// The folder to empty: non-empty and ending with <c>/</c>.
    /// </summary>
    public required string Prefix { get; init; }
}
