// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="YggdrasilProductsDesignApi.RetrieveAsync"/>.</summary>
public sealed record YggdrasilProductsDesignRetrieveOptions
{
    /// <summary>
    /// A recorded Spec version of <c>main</c>.
    /// </summary>
    public int? Version { get; init; }

    /// <summary>
    /// A release; wins over <c>version</c>. Neither: the release in Production, else on Staging, else
    /// the head of <c>main</c>.
    /// </summary>
    public Guid? Release { get; init; }
}
