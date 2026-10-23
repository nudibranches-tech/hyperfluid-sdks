// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="OntologyObjectTypesInstancesApi.RetrieveLinkAsync"/>.</summary>
public sealed record OntologyObjectTypesInstancesRetrieveLinkOptions
{
    /// <summary>
    /// Page size (1–200, default 50)
    /// </summary>
    public long? Limit { get; init; }

    /// <summary>
    /// Rows to skip (default 0)
    /// </summary>
    public long? Offset { get; init; }
}
