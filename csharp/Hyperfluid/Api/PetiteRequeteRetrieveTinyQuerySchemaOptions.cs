// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="PetiteRequeteApi.RetrieveTinyQuerySchemaAsync"/>.</summary>
public sealed record PetiteRequeteRetrieveTinyQuerySchemaOptions
{
    /// <summary>
    /// Re-introspect the cluster instead of serving the cached schema.
    /// </summary>
    /// <remarks>
    /// This is what the schema browser's refresh button sends. Absent or
    /// <c>false</c> is the normal path and answers from cache while it is warm.
    /// </remarks>
    public bool? Refresh { get; init; }
}
