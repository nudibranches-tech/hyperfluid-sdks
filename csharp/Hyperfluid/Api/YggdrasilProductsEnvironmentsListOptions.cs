// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="YggdrasilProductsEnvironmentsApi.ListAsync"/>.</summary>
public sealed record YggdrasilProductsEnvironmentsListOptions
{
    /// <summary>
    /// A Release: adds what pinning it does to each environment.
    /// </summary>
    public Guid? ReleaseId { get; init; }
}
