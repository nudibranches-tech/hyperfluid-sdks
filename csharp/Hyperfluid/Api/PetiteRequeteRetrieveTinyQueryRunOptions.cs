// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="PetiteRequeteApi.RetrieveTinyQueryRunAsync"/>.</summary>
public sealed record PetiteRequeteRetrieveTinyQueryRunOptions
{
    /// <summary>
    /// Seconds to wait for the run to finish before answering <c>running</c>
    /// (0 to 30, default 0).
    /// </summary>
    public long? WaitSeconds { get; init; }
}
