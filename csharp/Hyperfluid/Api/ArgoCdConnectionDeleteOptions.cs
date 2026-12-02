// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="ArgoCdConnectionApi.DeleteAsync"/>.</summary>
public sealed record ArgoCdConnectionDeleteOptions
{
    /// <summary>
    /// Close, as abandoned, the pauses and revision changes Hyperfluid holds on
    /// the Argo CD being left. Without it, they block the change.
    /// </summary>
    public bool? AbandonOpenRecords { get; init; }
}
