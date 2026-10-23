// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Net.Http;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization.Metadata;
using System.Threading;
using System.Threading.Tasks;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>The <c>support</c> operations, as <see cref="IHyperfluidClient.Support"/> exposes them; mock it in tests.</summary>
public interface ISupportApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ISupportApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>tickets</c> operations.</summary>
    ISupportTicketsApi Tickets { get; }
}

/// <summary>The <c>support</c> operations, returning the status and headers of the response with its body.</summary>
public interface ISupportApiWithRawResponse
{
    /// <summary>The <c>tickets</c> operations, returning the status and headers of the response with its body.</summary>
    ISupportTicketsApiWithRawResponse Tickets { get; }
}

/// <summary>The <c>support</c> operations. Get it from <see cref="HyperfluidClient.Support"/>.</summary>
public sealed partial class SupportApi : ISupportApi
{
    internal SupportApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Tickets = new(transport);
    }

    /// <inheritdoc cref="ISupportApi.WithRawResponse"/>
    public SupportApiWithRawResponse WithRawResponse { get; }

    ISupportApiWithRawResponse ISupportApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="ISupportApi.Tickets"/>
    public SupportTicketsApi Tickets { get; }

    ISupportTicketsApi ISupportApi.Tickets => Tickets;
}

/// <summary>The <c>support</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class SupportApiWithRawResponse : ISupportApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal SupportApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Tickets = new(transport);
    }

    /// <inheritdoc cref="ISupportApiWithRawResponse.Tickets"/>
    public SupportTicketsApiWithRawResponse Tickets { get; }

    ISupportTicketsApiWithRawResponse ISupportApiWithRawResponse.Tickets => Tickets;
}
