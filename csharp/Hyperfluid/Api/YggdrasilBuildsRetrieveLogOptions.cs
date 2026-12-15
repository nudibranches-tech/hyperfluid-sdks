// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="YggdrasilBuildsApi.RetrieveLogAsync"/>.</summary>
public sealed record YggdrasilBuildsRetrieveLogOptions
{
    /// <summary>
    /// The first line (from 1); 1 by default.
    /// </summary>
    public int? From { get; init; }

    /// <summary>
    /// The last line; 999 lines after <c>from</c> by default, never more than 4999 after it.
    /// </summary>
    public int? To { get; init; }
}
