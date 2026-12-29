// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="FlinkSavepointsApi.ListFlinkDeploymentSavepointsAsync"/>.</summary>
public sealed record FlinkSavepointsListFlinkDeploymentSavepointsOptions
{
    /// <summary>The <c>page</c> query parameter.</summary>
    public long? Page { get; init; }

    /// <summary>The <c>limit</c> query parameter.</summary>
    public long? Limit { get; init; }
}
