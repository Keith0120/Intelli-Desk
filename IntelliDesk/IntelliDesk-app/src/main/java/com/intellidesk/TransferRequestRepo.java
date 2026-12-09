package com.intellidesk;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import com.intellidesk.TransferRequest.Status;
public interface TransferRequestRepo extends JpaRepository<TransferRequest,Long> {
  @EntityGraph(attributePaths = {"ticket","ticket.submitter","ticket.assignee","ticket.category","ticket.priority","ticket.escalatedBy","requestedBy","preferred","decidedBy","newAssignee"})
  List<TransferRequest> findTop100ByOrderByCreatedAtDesc();
  @EntityGraph(attributePaths = {"ticket","ticket.submitter","ticket.assignee","ticket.category","ticket.priority","ticket.escalatedBy","requestedBy","preferred","decidedBy","newAssignee"})
  List<TransferRequest> findTop100ByRequestedByOrderByCreatedAtDesc(User u);
  @EntityGraph(attributePaths = {"ticket","ticket.submitter","ticket.assignee","ticket.category","ticket.priority","ticket.escalatedBy","requestedBy","preferred","decidedBy","newAssignee"})
  List<TransferRequest> findByTicketOrderByCreatedAtDesc(Ticket t);
  @EntityGraph(attributePaths = {"ticket","ticket.submitter","ticket.assignee","ticket.category","ticket.priority","ticket.escalatedBy","requestedBy","preferred","decidedBy","newAssignee"})
  Optional<TransferRequest> findById(Long id);
  List<TransferRequest> findByTicketAndStatus(Ticket t, Status s);
  boolean existsByTicketAndStatus(Ticket t, Status s);
}
