// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="PipelinesApi.TriggerAsync"/>.</summary>
public sealed record PipelinesTriggerOptions
{
    /// <summary>
    /// <c>now</c> (the default) starts the run at once; <c>offpeak</c> starts it at the
    /// beginning of the next off-peak window, or at once when a window is open
    /// or the platform has no off-peak calendar in force.
    /// </summary>
    public TriggerAt? At { get; init; }
}
