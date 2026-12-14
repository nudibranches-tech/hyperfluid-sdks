// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="YggdrasilProductsApi.RetrieveSpecAsync"/>.</summary>
public sealed record YggdrasilProductsRetrieveSpecOptions
{
    /// <summary>
    /// A recorded version of <c>main</c>; the head by default.
    /// </summary>
    public int? Version { get; init; }

    /// <summary>
    /// The open Change whose branch to read instead of <c>main</c>.
    /// </summary>
    public Guid? ChangeId { get; init; }
}
